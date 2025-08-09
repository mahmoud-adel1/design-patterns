package package2;

import java.util.ArrayList;
import java.util.List;

public class Product implements Observable{

    private String name;
    private String state;
    private List<Observer> observerList;

    public Product(String name) {
        this.name = name;
        this.observerList = new ArrayList<>();
    }

    @Override
    public void add(Observer observer) {
        observerList.add(observer);
    }

    @Override
    public void remove(Observer observer) {
        observerList.remove(observer);
    }

    @Override
    public void notifyAllObservers() {
        observerList.forEach(observer -> observer.update(name + " " + state));
    }

    public void setState(boolean state) {
        this.state = state ? "Available" : "Not Available";
        notifyAllObservers();
    }
}
