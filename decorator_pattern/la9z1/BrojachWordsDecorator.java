package la9z1;

import java.util.List;

public class BrojachWordsDecorator extends DocumentDecorator{
    public BrojachWordsDecorator(IDocument wrappedDocument) {
        super(wrappedDocument);
    }

    @Override
    public String getId() {
        return wrappedDocument.getId();
    }

    @Override
    public List<String> getText() {
        List<String> prethoden_tekst=wrappedDocument.getText();
        int broj_zboroj=prethoden_tekst.stream().mapToInt(red->red.split("\\s+").length).sum();
        String nov_red=String.format("Words: %d",broj_zboroj);
//        wrappedDocument.getText().add(nov_red);
//        return wrappedDocument.getText();

//        List<String> nova=wrappedDocument.getText();
        prethoden_tekst.add(nov_red);
        return prethoden_tekst;
    }
}
