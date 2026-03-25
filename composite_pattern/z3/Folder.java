package z3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Folder implements IFile{
    private String ime;
    private List<IFile> children;

    public Folder(String ime) {
        this.ime = ime;
        this.children=new ArrayList<>();
    }

    public Folder() {
        this.ime="";
        this.children=new ArrayList<>();
    }

    @Override
    public String getFileName() {
        return ime;
    }

    @Override
    public long getFileSize() {
        return children.stream().mapToLong(ch->ch.getFileSize()).sum(); //rekurzivno oti deteto mozhi da bidi ili file ili folder
    }

    @Override
    public String getFileInfo(int indent) {
        StringBuilder indentString=new StringBuilder();
        for (int i=0;i<indent;i++){
            indentString.append("\t");
        }
        StringBuilder finalSb=new StringBuilder();
        finalSb.append(String.format("%sFolder name: %10s Folder size: %10d\n",indentString.toString(),ime,getFileSize()));
        children.forEach(ch->finalSb.append(ch.getFileInfo(indent+1)));

        return finalSb.toString();
    }

    @Override
    public void sortBySize() {
//        children=children.stream().sorted(Comparator.comparing(ch->ch.getFileSize())).collect(Collectors.toList());
        children.forEach(IFile::sortBySize);

        children = children.stream()
                .sorted(
                        Comparator
                                .comparingLong(IFile::getFileSize)
                                .thenComparing(IFile::getFileName)
                )
                .collect(Collectors.toList());
    }

    @Override
    public long findLargestFile() {
        return children.stream().mapToLong(child->child.findLargestFile()).max().orElse(0);
        //ako ne morashe samo files so child.getGolemina()
    }

    @Override
    public int getType() {
        return 2;
    }

    public void addFile(IFile file){
        for (IFile child:children)
        {
            if (child.getFileName().equals(file.getFileName()))
                throw new FileNameExistsException(String.format("There is already a file named %s in the folder %s",file.getFileName(),ime));
        }
        children.add(file);


    }
}
