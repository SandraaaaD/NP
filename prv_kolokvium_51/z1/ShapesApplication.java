package z1;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class ShapesApplication {
    private List<Canvas> lista_canvasi;

    public ShapesApplication() {
        this.lista_canvasi=new ArrayList<>();
    }


    public int readCanvases(InputStream in) {
        BufferedReader reader=new BufferedReader(new InputStreamReader(in));
        lista_canvasi=reader.lines()
                .filter(Objects::nonNull)
                .map(red->Canvas.createCanvas(red))
                .collect(Collectors.toList());


//        lista_canvasi.stream().forEach(canvas-> System.out.println(canvas));
        int brojac=0;
        for (Canvas canvas:lista_canvasi){
            brojac+=canvas.broj_kvadrati();
        }

        return brojac;
    }

    public void printLargestCanvasTo(PrintStream out) {
        System.out.println(lista_canvasi.stream().max(Canvas::compareTo).orElse(null));
    }
}
