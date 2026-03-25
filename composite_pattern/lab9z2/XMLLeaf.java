package lab9z2;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class XMLLeaf implements XMLComponent{
    String tip;
    String vrednost;
    Map<String,String> mapa_atributi;

    public XMLLeaf(String tip, String vrednost) {
        this.tip = tip;
        this.vrednost = vrednost;
        this.mapa_atributi=new LinkedHashMap<>();
    }

    @Override
    public void addAttribute(String t, String vr) {
        mapa_atributi.put(t,vr);
    }

    @Override
    public String toString(int indent) {
        StringBuilder sb=new StringBuilder();

        //prvo indent da klajme
        for (int i=0;i<indent;i++)
            sb.append(" ");

        //go redime elementot vo eden red
        sb.append("<"+tip+" ");


        for (String key: mapa_atributi.keySet()){
            sb.append(String.format("%s=\"%s\" ",key,mapa_atributi.get(key)));
        }

        sb.deleteCharAt(sb.length()-1);
        sb.append(">");

        sb.append(vrednost);
        sb.append("</"+tip+">");

        return sb.toString();
    }
}
