package package1;

public class ConcreateObserver extends Observer{

    private String name;

    public ConcreateObserver(String name, Subject subject) {
        this.name = name;
        this.subject = subject;
        this.subject.attach(this);
    }

    public void hit() {
        this.subject.setState("Hit");
    }

    @Override
    public void update() {
        System.out.println(name + " Heard: " + subject.getState());
    }
}
