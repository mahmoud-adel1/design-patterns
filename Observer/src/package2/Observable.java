package package2;

public interface Observable {
    void add(Observer observer);
    void remove(Observer observer);
    void notifyAllObservers();
}
