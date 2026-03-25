package chatbot;

public class Attachment {
    String fileName;
    int fileSizeInMb;

    public Attachment(String fileName, int fileSizeInMb) {
        this.fileName = fileName;
        this.fileSizeInMb = fileSizeInMb;
    }

    public String getFileName() {
        return fileName;
    }

    public int getFileSizeInMb() {
        return fileSizeInMb;
    }
}



