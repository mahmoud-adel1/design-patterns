package package1;

public class Main {
    public static void main(String[] args) {
        Component component = new Component();
        NewInterface adapter = new OldToNewAdapter(component);
        System.out.println(adapter.hasMoreElement());

    }
}
