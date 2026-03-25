package la9z1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DocumentTest {
    static void main() {
        DocumentViewer documentViewer=new DocumentViewer();


        Scanner sc = new Scanner(System.in);
        String linija;
        int broj_t=Integer.parseInt(sc.nextLine());
        for (int i=0;i<broj_t;i++){
            linija=sc.nextLine();
            String id=linija;
            List<String> text=new ArrayList<>();
            int br_redoj=Integer.parseInt(sc.nextLine());

            for (int j=0;j<br_redoj;j++){
                linija=sc.nextLine();
                text.add(linija);
            }

            documentViewer.addDocument(id,text);
        }


        while (!(linija=sc.nextLine()).equals("exit")){
            String [] parts=linija.split("\\s+");
            String broj_dok=parts[1];
            IDocument document=documentViewer.mapa_documents.get(broj_dok);

            if (parts[0].equals("display")){
                System.out.println(String.format("=== Document %s ===",broj_dok));
                document.getText().stream().forEach(red-> System.out.println(red));
            }

            else if (parts[0].equals("enableLineNumbers"))
                document=new NumerirachkiDecorator(document);
            else if (parts[0].equals("enableWordCount"))
                document=new BrojachWordsDecorator(document);
            else if (parts[0].equals("enableRedaction"))
            {
                List<String> zabraneti=new ArrayList<>();
                for (int i=2;i<parts.length;i++){
                    zabraneti.add(parts[i]);
                }

                document=new DzvezdaDecorator(document,zabraneti);
            }


            documentViewer.mapa_documents.put(broj_dok,document);
        }
    }

}
