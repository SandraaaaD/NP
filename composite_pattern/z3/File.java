package z3;

public class File implements IFile{
    private String ime;
    private long golemina;

    public File(String ime, long golemina) {
        this.ime = ime;
        this.golemina = golemina;
    }

//    public String getIme() {
//        return ime;
//    }
//
//    public long getGolemina() {
//        return golemina;
//    }

    @Override
    public String getFileName() {
        return ime;
    }

    @Override
    public long getFileSize() {
        return golemina;
    }

    @Override
    public String getFileInfo(int indent) {
        StringBuilder indentString=new StringBuilder();
        for (int i=0;i<indent;i++){
            indentString.append("\t");
        }
//        String space=" ".repeat(indent);
        return String.format("%sFile name: %10s File size: %10d\n",indentString.toString(),ime,golemina);
    }

    @Override
    public void sortBySize() {
        //Ne praj nishto oti e leaf
    }

    @Override
    public long findLargestFile() {
        return golemina;
    }

    @Override
    public int getType() {
        return 1;
    }
}
