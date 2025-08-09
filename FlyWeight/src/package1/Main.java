package package1;

public class Main {
    public static void main(String[] args) {
        Forest forest = new Forest();
        forest.plantTree(10, 10, "Oak", "Green", "Rough");
        forest.plantTree(10, 10, "Oak", "Green", "Rough");
        forest.plantTree(10, 10, "Pine", "Dark Green", "Smooth");
        forest.draw();
        System.out.println(TreeFactory.getTreeTypeSize());
    }
}
