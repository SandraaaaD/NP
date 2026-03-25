package lab9z2;

import java.util.*;

public class XMLComposite implements XMLComponent{
    String tip;
    List<XMLComponent> lista_deca;
    Map<String,String> mapa_atributi;

    public XMLComposite(String tip) {
        this.tip = tip;
        this.lista_deca=new ArrayList<>();
        this.mapa_atributi=new LinkedHashMap<>();
    }

    @Override
    public void addAttribute(String t, String vr) {
        mapa_atributi.put(t,vr);
    }

    public void addComponent(XMLComponent dete) {
        lista_deca.add(dete);
    }

    @Override
    public String toString(int indent) {
        StringBuilder sb=new StringBuilder();

        //prvo indent da klajme
        for (int i=0;i<indent;i++)
            sb.append(" ");

        sb.append("<"+tip+" ");


        for (String key: mapa_atributi.keySet()){
            sb.append(String.format("%s=\"%s\" ",key,mapa_atributi.get(key)));
        }
        sb.append(">");

        //decata
        for (XMLComponent dete:lista_deca){
            sb.append("\n");
            sb.append(dete.toString(indent+4));
        }
        sb.append("\n");
         //

        //na poslednoto isto indent
        for (int i=0;i<indent;i++)
            sb.append(" ");
        sb.append("</"+tip+">");

        return sb.toString();
    }

}
