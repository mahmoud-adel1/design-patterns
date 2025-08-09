package package2;

import java.util.HashMap;
import java.util.Map;

public class Context {
    private Map<String,Double> variables = new HashMap<>();

    public void setVariable(String name, double value) {
        variables.put(name, value);
    }

    public double getVariable(String name) {
        return variables.getOrDefault(name, 0.0);
    }
}
