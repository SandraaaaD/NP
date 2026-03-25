package z29;

import java.util.*;
import java.util.stream.Collectors;

public class PayrollSystem {
    public static Map<String,Double> hourlyRateByLevel;
    public static Map<String,Double> ticketRateByLevel;
    public List<Employee> lista_employees;

    public PayrollSystem(Map<String, Double> hourlyRateByLevel, Map<String, Double> ticketRateByLevel) {
        this.ticketRateByLevel = ticketRateByLevel;
        this.hourlyRateByLevel = hourlyRateByLevel;
        this.lista_employees=new ArrayList<>();
    }


    public Employee createEmployee(String linija) {
        String [] prvo = linija.split("\\s+");

        String [] parts=prvo[0].split(";");
        String tip=parts[0];
        String ime=parts[1];
        String level=parts[2];
        Employee employee=null;
        if (tip.equals("H")){
            double hours=Double.parseDouble(parts[3]);
            employee=new HourlyEmployee(ime,level,hours);
        }

        else
        {
            List<Integer> tickets=new ArrayList<>();
            for (int i=3;i<parts.length;i++){
                tickets.add(Integer.parseInt(parts[i]));

            }
            employee=new FreelanceEmployee(ime,level,tickets);
        }


        if (prvo.length>1)
        {
            if (prvo[1].contains("%")){
                double bonus=Double.parseDouble(prvo[1].substring(0, prvo[1].length()-1));

                if (bonus>20){
                    throw new BonusNotAllowedException("procentialen bonus exception");
                }
                employee=new PercentageBonusDecorator(employee,bonus);
            }
            else {
                double bonus=Double.parseDouble(prvo[1]);
                if (bonus>1000){
                    throw new BonusNotAllowedException("fixed bonus exception");
                }
                employee=new FixedBonusDecorator(employee,bonus);
            }
        }

        lista_employees.add(employee);
        return employee;
    }

    public Map<String, Double> getOvertimeSalaryForLevels() {
        return lista_employees.stream().filter(emp->emp.getPrekuvremeno()!=0).collect(Collectors.groupingBy(
                emp->emp.getLevel(),
                TreeMap::new,
                Collectors.summingDouble(Employee::getPrekuvremeno)
        ));
    }

    public void printStatisticsForOvertimeSalary() {
    }

    public Map<String, Integer> ticketsDoneByLevel()  {
        return lista_employees.stream().filter(emp->emp.getSumaTicketi()!=-1).collect(Collectors.groupingBy(
                emp->emp.getLevel(),
                TreeMap::new,
                Collectors.summingInt(Employee::getSumaTicketi)
        ));
    }

    public List<Employee> getFirstNEmployeesByBonus (int n){
        return lista_employees.stream().sorted(Comparator.comparing(Employee::getBonus).reversed()).limit(n).collect(Collectors.toList());
    }
}
