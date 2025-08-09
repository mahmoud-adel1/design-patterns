package package1;

import java.util.List;

public abstract class Subject {
    private List<Observer> observers;

    public Subject(List<Observer> observers) {
        this.observers = observers;
    }

    public void attach(Observer observer) {
        observers.add(observer);
    }

    public void deAttach(Observer observer) {
        observers.remove(observer);
    }

    public void notifyAllObservers() {
        observers.forEach(Observer::update);
    }

    public abstract void setState(String state);
    public abstract String getState();




}
