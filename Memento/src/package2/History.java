package package2;

import java.util.ArrayList;
import java.util.List;

public class History {
    private List<DocumentMemento> documentMementos;

    public History() {
        documentMementos = new ArrayList<>();
    }

    public void addMemento(DocumentMemento documentMemento) {
        documentMementos.add(documentMemento);
    }

    public DocumentMemento getMemento(int index) {
        return documentMementos.get(index);
    }
}
