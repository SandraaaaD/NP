package z14;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Component implements IComponent{
    String color;
    int weight;
    List<IComponent> lista_deca;

    public Component(String color, int weight) {
        this.color = color;
        this.weight = weight;
        this.lista_deca=new ArrayList<>();
    }

    public void addComponent(Component component){
        lista_deca.add(component);
    }


    @Override
    public String getColor() {
        return color;
    }

    @Override
    public int getWeight() {
        return weight;
    }



    @Override
    public List<IComponent> getLista_deca() {
        return lista_deca;
    }


    @Override
    public int compareTo(IComponent other) {
        if (Integer.compare(this.getWeight(),other.getWeight())!=0)
            return Integer.compare(this.getWeight(),other.getWeight());
        else
            return this.getColor().compareTo(other.getColor());
    }


    public String toString(int indent) {
        StringBuilder sb=new StringBuilder();
        for (int i=0;i<indent;i++){
            sb.append("-");
        }

        sb.append(weight+":"+color+"\n");

        lista_deca=lista_deca.stream().sorted().collect(Collectors.toList());
        for (IComponent dete: lista_deca){
            sb.append(dete.toString(indent+3));
        }

        return sb.toString();
    }
    @Override
    public void changeColorComponent(int weight, String color){
        if (this.weight<weight)
            this.color=color;
        for (IComponent dete: lista_deca){
            dete.changeColorComponent(weight, color);
        }
    }
}
