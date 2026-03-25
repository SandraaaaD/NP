package z14;

import java.util.List;

public interface IComponent extends Comparable<IComponent>{

    String getColor();
    int getWeight();
    List<IComponent> getLista_deca();


    public String toString(int indent);

    void changeColorComponent(int weight, String color);



}
