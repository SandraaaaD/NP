package la9z1;

public abstract class DocumentDecorator implements IDocument{
    IDocument wrappedDocument;

    public DocumentDecorator(IDocument wrappedDocument) {
        this.wrappedDocument = wrappedDocument;
    }
}
