package z20;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Subtitles {
    private List<EdenSubtitle> lista_subtitles;

    public Subtitles() {
        this.lista_subtitles=new ArrayList<>();
    }

    public int loadSubtitles(InputStream inputStream) throws IOException {
        BufferedReader reader=new BufferedReader(new InputStreamReader(inputStream));

        while (true){
            String linija;

            linija=reader.readLine();

            if (linija!=null && !linija.isEmpty())
            {
                String broj=linija;

                String dati=reader.readLine();
                String []parts=dati.split(" --> ");
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss,SSS");
                LocalTime vreme_pochetok=LocalTime.parse(parts[0],formatter);
                LocalTime vreme_kraj=LocalTime.parse(parts[1],formatter);


                StringBuilder prevod=new StringBuilder();
                while ((linija=reader.readLine())!=null && !linija.isEmpty()){
                    prevod.append(linija+"\n");
                }


                lista_subtitles.add(new EdenSubtitle(broj,vreme_pochetok,vreme_kraj,prevod.toString()));
            }

            else
                break;
        }

        return lista_subtitles.size();
    }


    public void print(){
        lista_subtitles.stream().forEach(s-> System.out.println(s));
    }


    public void shift(int ms){
        Duration d = Duration.ofMillis(ms);
        if (ms>0)
        {
            lista_subtitles.stream().forEach(sub->sub.setVreme_pochetok(sub.getVreme_pochetok().plus(d)));
            lista_subtitles.stream().forEach(sub->sub.setVreme_kraj(sub.getVreme_kraj().plus(d)));

        }


        else
        {
            lista_subtitles.stream().forEach(sub->sub.setVreme_pochetok(sub.getVreme_pochetok().plus(d)));
            lista_subtitles.stream().forEach(sub->sub.setVreme_kraj(sub.getVreme_kraj().plus(d)));
        }


    }
}
