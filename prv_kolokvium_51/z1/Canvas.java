package z1;

import java.util.ArrayList;
import java.util.List;

public class Canvas implements Comparable<Canvas>{
    private String canvas_id;
    private List<Integer> sizes;

    public Canvas(String canvas_id, List<Integer> sizes) {
        this.canvas_id = canvas_id;
        this.sizes=sizes;
    }

    public String getCanvas_id() {
        return canvas_id;
    }

    public List<Integer> getSizes() {
        return sizes;
    }

    public static Canvas createCanvas(String line){
        String [] parts=line.split("\\s+");
        String canvas_id=parts[0];

        List<Integer> strani=new ArrayList<>();
        for (int i=1;i< parts.length;i++){
            strani.add(Integer.parseInt(parts[i]));
        }

        return new Canvas(canvas_id,strani);

    }

    public int broj_kvadrati(){
        return sizes.size();
    }

    public int vk_perimetar(){
        int brojac=0;
        for (Integer size:sizes){
            brojac+=(4*size);
        }
        return brojac;
    }



    @Override
    public String toString() {
        return canvas_id +" "+broj_kvadrati()+" "+ vk_perimetar();
    }

    @Override
    public int compareTo(Canvas other) {
        return Integer.compare(vk_perimetar(),other.vk_perimetar());
    }
}
