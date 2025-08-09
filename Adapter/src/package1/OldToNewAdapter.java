package package1;

public class OldToNewAdapter implements NewInterface{

    private Component component;

    public OldToNewAdapter(Component component) {
        this.component = component;
    }

    @Override
    public boolean hasMoreElement() {
        return component.hasNext();
    }

    @Override
    public Object next() {
        return component.nextElement();
    }
}
