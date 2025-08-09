package package1;

import java.util.ArrayList;
import java.util.List;

public class ConcreateSubject extends Subject{

    private String state;

    public ConcreateSubject() {
        super(new ArrayList<>());
    }


    @Override
    public void setState(String state) {
        this.state = state;
        this.notifyAllObservers();
    }

    @Override
    public String getState() {
        return state;
    }
}
