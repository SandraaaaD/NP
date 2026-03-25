package la9z1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DzvezdaDecorator extends DocumentDecorator{
    List<String> forbiddenWords;
    public DzvezdaDecorator(IDocument wrappedDocument, List<String> forbiddenWords) {
        super(wrappedDocument);
        this.forbiddenWords=forbiddenWords;
    }

    @Override
    public String getId() {
        return wrappedDocument.getId();
    }

    @Override
    public List<String> getText() {
//        List<String> prethoden_tekst=wrappedDocument.getText();
//        return prethoden_tekst.stream().map(red->{
//            String [] parts=red.split("\\s+");
//            List<String>r=Arrays.asList(parts);
//
//            List<String> nov_red=new ArrayList<>();
//            for (int i=0;i<r.size();i++){
//                if (forbiddenWords.contains(r.get(i).toLowerCase()))
//                    nov_red.add("*");
//                else
//                    nov_red.add(r.get(i));
//            }
//
//            StringBuilder sb=new StringBuilder();
//            for (String zb:nov_red)
//                sb.append(zb+" ");
//
//
//            return sb.toString().trim();
//        }).collect(Collectors.toList());


        List<String> prethoden_tekst=wrappedDocument.getText();
        List<String> nov_tekst=new ArrayList<>();
        for (String red:prethoden_tekst){
            String [] parts=red.split("\\s+");
            List<String>r=Arrays.asList(parts);

            List<String> nov_red=new ArrayList<>();
            for (int i=0;i<r.size();i++){
                if (forbiddenWords.contains(r.get(i).toLowerCase()))
                    nov_red.add("*");
                else
                    nov_red.add(r.get(i));
            }

            StringBuilder sb=new StringBuilder();
            for (String zb:nov_red)
                sb.append(zb+" ");


            nov_tekst.add(sb.toString().trim());
        }

        return nov_tekst;
    }
}
