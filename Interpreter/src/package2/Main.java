package package2;

public class Main {
    public static void main(String[] args) {
        Context context = new Context();
        context.setVariable("x",10);
        context.setVariable("y",15);

        Expression expression = new AddExpression(
                new AddExpression(new VariableExpression("x"),
                                new VariableExpression("y")),
                new NumberExpression(2)
        );

        System.out.println(expression.interpret(context));
    }
}
