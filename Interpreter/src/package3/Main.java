package package3;

public class Main {
    public static void main(String[] args) {
        String context = "Bears Tigers";
        System.out.println(buildInterpreterTree().interpret(context));
    }

    public static Expression buildInterpreterTree() {
        Expression terminal1 = new TerminalExpression("Lions");
        Expression terminal2 = new TerminalExpression("Tigers");
        Expression terminal3 = new TerminalExpression("Bears");

        Expression expression1 = new AndExpression(terminal2, terminal3);
        Expression expression2 = new OrExpression(terminal1, expression1);

        return new AndExpression(terminal3, expression2);

    }
}
