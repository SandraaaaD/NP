package z14;

import java.util.Map;
import java.util.TreeMap;

public class Window {
    String name;
    Map<Integer,IComponent> mapa_components;

    public Window(String name) {
        this.name = name;
        this.mapa_components=new TreeMap<>();
    }

    void addComponent(int position, Component component){
        if (!mapa_components.containsKey(position))
            mapa_components.put(position,component);
        else
            throw new InvalidPositionException(String.format("Invalid position %d, alredy taken!",position));
    }

    @Override
    public String toString() {
        StringBuilder sb=new StringBuilder();
        sb.append("WINDOW ").append(name).append("\n");
        int i=1;
        for (Integer key: mapa_components.keySet()){
            sb.append(i+":");
            i++;

            sb.append(mapa_components.get(key).toString(0));
        }

        return sb.toString();
    }

    void changeColor(int weight, String color){
        for (Integer key: mapa_components.keySet()){
            mapa_components.get(key).changeColorComponent(weight,color);
        }
    }


    void swichComponents(int pos1, int pos2){
        IComponent component_pos1= mapa_components.get(pos1);
        IComponent component_pos2= mapa_components.get(pos2);

        mapa_components.put(pos1,component_pos2);
        mapa_components.put(pos2,component_pos1);


    }
}
