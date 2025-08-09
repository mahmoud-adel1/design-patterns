package package2;

public class Document {
    private String content;

    public Document(String content) {
        this.content = content;
    }


    public void write(String content) {
        this.content += content;
    }

    public String getContent() {
        return content;
    }

    public DocumentMemento createMemento() {
        return new DocumentMemento(content);
    }

    public void restoreFromMemento(DocumentMemento documentMemento) {
        this.content = documentMemento.getContent();
    }

}
