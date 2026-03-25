package z29vtorpat;

import z29.BonusNotAllowedException;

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
                    throw new BonusNotAllowedException(String.format("Bonus of %.2f %% is not allowed",bonus));
                }
                employee=new PercentageBonusDecorator(employee,bonus);
//                employee.updateBonus(employee.getBonus());
            }
            else {
                double bonus=Double.parseDouble(prvo[1]);
                if (bonus>1000){
                    throw new BonusNotAllowedException("fixed bonus exception");
                }
                employee=new FixedBonusDecorator(employee,bonus);
//                employee.updateBonus(employee.getBonus());
            }
        }

        lista_employees.add(employee);

        return employee;
    }

    public Map<String, Double> getOvertimeSalaryForLevels() {
        return lista_employees.stream().filter(emp->emp.getPlataZaOvertimeVoHourly()>-1).collect(Collectors.groupingBy(
                emp->emp.getLevel(),
                HashMap::new,
                Collectors.summingDouble(emp-> emp.getPlataZaOvertimeVoHourly())
        ));
    }

    public void printStatisticsForOvertimeSalary() {
        System.out.println(String.format("Statistics for overtime salary: Min: %.2f Average: %.2f Max: %.2f Sum: %.2f",
                lista_employees.stream().filter(e->e.getPlataZaOvertimeVoHourly()>-1).map(emp-> emp.getPlataZaOvertimeVoHourly()).min(Double::compare).orElse(0.0),
                lista_employees.stream().filter(e->e.getPlataZaOvertimeVoHourly()>-1).mapToDouble(emp-> emp.getPlataZaOvertimeVoHourly()).average().orElse(0.0),
                lista_employees.stream().filter(e->e.getPlataZaOvertimeVoHourly()>-1).map(emp-> emp.getPlataZaOvertimeVoHourly()).max(Double::compare).orElse(0.0),
                lista_employees.stream().filter(e->e.getPlataZaOvertimeVoHourly()>-1).mapToDouble(emp-> emp.getPlataZaOvertimeVoHourly()).sum()
                ));
    }

    public Map<String, Integer> ticketsDoneByLevel()  {
        return lista_employees.stream().filter(emp->emp.getTicketPoints()!=null).collect(Collectors.groupingBy(
                emp->emp.getLevel(),
                HashMap::new,
                Collectors.summingInt(emp-> emp.getTicketPoints().size())
        ));
    }

    public List<Employee> getFirstNEmployeesByBonus (int n){
        return lista_employees.stream().sorted(Comparator.comparing(Employee::getBonus).reversed()).limit(n).collect(Collectors.toList());
    }
}

