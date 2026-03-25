package z42;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DailyTemperatures {

    private List<EdenDen> lista_denovi;

    DailyTemperatures(){
        this.lista_denovi=new ArrayList<>();
    }

    public double celziusToFarenhajt(double temp){
        return (1.0*temp*9/5)+32;
    }

    public double farenhajtToCelzius(double temp){
        return (1.0*(temp-32)*5)/9;
    }

    void readTemperatures(InputStream inputStream) throws IOException {
        BufferedReader reader=new BufferedReader(new InputStreamReader(inputStream));

        String linija;
        while ((linija=reader.readLine())!=null && !linija.isEmpty()){
            String [] parts=linija.split("\\s+");
            String den=parts[0];
            List<Double> temp=new ArrayList<>();
            for (int i=1;i< parts.length;i++){
                double temperatura=Integer.parseInt(parts[i].substring(0,parts[i].length()-1));
                String merna_ed=parts[i].substring(parts[i].length()-1);

                if (merna_ed.equals("F")){
                    temperatura=farenhajtToCelzius(temperatura);
                }

                temp.add(temperatura);
            }

            lista_denovi.add(new EdenDen(den,temp));
        }

//        lista_denovi.stream().forEach(den-> System.out.println(den));
    }


    void writeDailyStats(OutputStream outputStream, char scale){
        lista_denovi=lista_denovi.stream().sorted().collect(Collectors.toList());
        if (scale=='F')
        {

            for (EdenDen den:lista_denovi){
                List<Double> vo_f=new ArrayList<>();
                for (Double temp:den.getTemperaturi())
                    vo_f.add(celziusToFarenhajt(temp));

                den.setTemperaturi(vo_f);

                System.out.println(String.format("%s: Count: %d Min:  %.2fC Max: %.2fC Avg: %.2fC",den.getDen(),den.count(),den.min(),den.max(),den.average()));
            }
        }

        else
            for (EdenDen den:lista_denovi){
                System.out.println(String.format("%s: Count: %d Min:  %.2fC Max: %.2fC Avg: %.2fC",den.getDen(),den.count(),den.min(),den.max(),den.average()));
            }


    }
}
