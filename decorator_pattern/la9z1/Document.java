package la9z1;

import java.util.List;

public class Document implements IDocument{
    String id;
    List<String> text;

    public Document(String id, List<String> text) {
        this.id = id;
        this.text = text;
    }


    @Override
    public String getId() {
        return id;
    }


    @Override
    public List<String> getText() {
        return text;
    }

}
