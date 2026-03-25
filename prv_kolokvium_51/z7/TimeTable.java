package z7;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class TimeTable {
    private List<Time> lista_times;

    public TimeTable() {
        this.lista_times = new ArrayList<>();
    }


    public void readTimes(InputStream in) {
        BufferedReader reader=new BufferedReader(new InputStreamReader(in));
        lista_times=reader.lines().filter(Objects::nonNull).map(linija-> {
            try {
                return Time.createTIme(linija);
            } catch (UnsupportedFormatException e) {
                System.out.println("UnsupportedFormatException: "+e.getMessage());
                return null;

            } catch (InvalidTimeException e) {
                System.out.println("InvalidTimeException: "+e.getMessage());
                return null;
            }
        }).filter(Objects::nonNull).collect(Collectors.toList());

        lista_times.stream().forEach(time-> System.out.println(time));
    }

    public void writeTimes(PrintStream out, TimeFormat format) {
        PrintWriter writer=new PrintWriter(out);

        if (format==TimeFormat.FORMAT_24)
            lista_times.stream().sorted().forEach(time-> writer.println(time));
        else
            lista_times.stream().sorted().forEach(time-> writer.println(Am_Pm(time)));

        writer.flush();
    }

    public String Am_Pm(Time time){

        if (time.getChas()==0){
            return 12+":"+time.getMinuti()+" AM";
        }
        else if(time.getChas()>=1 && time.getChas()<=12){
            return time.getChas()+":"+time.getMinuti()+" AM";
        }

        else if(time.getChas()==12){
            return 12+":"+time.getMinuti()+" PM";
        }

        else {
            return (time.getChas()-12)+":"+time.getMinuti()+" PM";
        }
    }




//    public void readTimes(InputStream in) throws UnsupportedFormatException {
//        BufferedReader reader = new BufferedReader(new InputStreamReader(in));
//
//        for (String linija : reader.lines().filter(Objects::nonNull).toList()) {
//            String[] parts = linija.split("[:\\.]");
//            if (parts.length == 1) {
//
//                throw new UnsupportedFormatException(parts[0]); // main ќе го фати
//                lista_times.forEach(System.out::println);
//            }
//            int chas = Integer.parseInt(parts[0]);
//            int minuti = Integer.parseInt(parts[1]);
//            lista_times.add(new Time(chas, minuti));
//        }
//
//
//    }



}
