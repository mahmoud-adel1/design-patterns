package package1;

public class Main {
    public static void main(String[] args) {
        Subject subject = new ConcreateSubject();
        ConcreateObserver observer1 = new ConcreateObserver("Khalid",subject);
        ConcreateObserver observer2 = new ConcreateObserver("Sayed",subject);
        ConcreateObserver observer3 = new ConcreateObserver("Ali",subject);

        observer1.hit();

    }
}
