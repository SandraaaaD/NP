package z28;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class PayrollSystem {
    List<Employee> lista_employee;
    static Map<String,Double> hourlyRateByLevel;
    static Map<String,Double> ticketRateByLevel;

    public PayrollSystem(Map<String, Double> ticketRateByLevel, Map<String, Double> hourlyRateByLevel) {
        this.ticketRateByLevel = ticketRateByLevel;
        this.hourlyRateByLevel = hourlyRateByLevel;
        this.lista_employee=new ArrayList<>();
    }

    public List<Employee> getLista_employee() {
        return lista_employee;
    }

    public Map<String, Double> getHourlyRateByLevel() {
        return hourlyRateByLevel;
    }

    public Map<String, Double> getTicketRateByLevel() {
        return ticketRateByLevel;
    }

    void readEmployees (InputStream is) throws IOException {
        BufferedReader reader=new BufferedReader(new InputStreamReader(is));
        String linija;
        while ((linija=reader.readLine())!=null && !linija.isEmpty()){
            String [] parts=linija.split(";");

            String tip=parts[0];
            String id=parts[1];
            String level=parts[2];
            if (tip.equals("H")){
                double hours=Double.parseDouble(parts[3]);
                lista_employee.add(new HourlyEmployee(id,level,hours));
            }
            else {
                List<Integer> ticketPoints=new ArrayList<>();
                for (int i=3;i<parts.length;i++){
                    ticketPoints.add(Integer.parseInt(parts[i]));
                }
                lista_employee.add(new FreelanceEmployee(id,level,ticketPoints));
            }
        }

    }

    public Map<String, Set<Employee>> printEmployeesByLevels (OutputStream os, Set<String> levels){
        PrintWriter printWriter=new PrintWriter(os);

        Map<String, Set<Employee>> mapa=lista_employee.stream().sorted().collect(Collectors.groupingBy(
                employee -> employee.getLevel(),
                TreeMap::new,
                Collectors.toCollection(TreeSet::new)
        ));


        Map<String, Set<Employee>> nova=new TreeMap<>();

        for (String level:levels){
            if (mapa.get(level)!=null)
            {
                nova.put(level,mapa.get(level));
            }
        }

        return nova;
    }

//    public Map<String,Double> vratiMapa(){
//        Map<String,Double> mapa=new HashMap<>();

//        for (Employee e:lista_employee){
//            if (!mapa.containsKey(e.getId()))
//                mapa.putIfAbsent(e.getId(),e.plata());
//            else
//            {
//                double dosega_vr=mapa.get(e.getId());
//                dosega_vr+=e.plata();
//                mapa.put(e.getId(),dosega_vr);
//            }
//        }

//        return lista_employee.stream().sorted().collect(Collectors.groupingBy(
//                employee -> employee.getId(),
//                TreeMap::new,
//                Collectors.to
//
//
//        ))

    }

