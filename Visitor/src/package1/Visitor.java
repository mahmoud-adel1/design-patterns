package package1;

public interface Visitor {
    void visit(Circle circle);
    void visit(Square square);
    void visit(Rectangle rectangle);
    void visit(Triangle triangle);
}
