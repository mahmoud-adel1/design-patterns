package package1;

public class PlainPizza implements Pizza{
    @Override
    public String getDescription() {
        return "Plain Pizza";
    }

    @Override
    public Double cost() {
        return 10.0;
    }
}
