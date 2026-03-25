package la9z1;

import java.util.ArrayList;
import java.util.List;

public class NumerirachkiDecorator extends DocumentDecorator{
    public NumerirachkiDecorator(IDocument wrappedDocument) {
        super(wrappedDocument);
    }

    @Override
    public String getId() {
        return wrappedDocument.getId();
    }

    @Override
    public List<String> getText() {
        List<String> prethoden_tekst=wrappedDocument.getText();
        int golemina=prethoden_tekst.size();
        List<String> nov_tekst=new ArrayList<>();
        for (int i=0;i<golemina;i++){
            nov_tekst.add(String.format("%d: ",i+1)+prethoden_tekst.get(i));
        }
        return nov_tekst;
    }

}
