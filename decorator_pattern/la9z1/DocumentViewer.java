package la9z1;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DocumentViewer {
    Map<String,IDocument> mapa_documents;

    public DocumentViewer() {
        this.mapa_documents=new HashMap<>();
    }

    public void addDocument(String id, List<String> text){
        mapa_documents.put(id,new Document(id,text));
    }


}
