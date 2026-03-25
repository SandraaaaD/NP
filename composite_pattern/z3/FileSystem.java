package z3;

public class FileSystem{
    Folder root;

    public FileSystem() {
        this.root = new Folder("root");
    }

    public void addFile(Folder folder) throws FileNameExistsException {
        root.addFile(folder);
    }

    public void sortBySize() {
        root.sortBySize();
    }

    public long findLargestFile() {
        return root.findLargestFile();

    }

    @Override
    public String toString() {
        return root.getFileInfo(0);
    }


}
