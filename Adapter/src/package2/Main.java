package package2;

public class Main {
    public static void main(String[] args) {
        OldPrinter printer = new Printer();
        printer.oldPrint();
        System.out.println("-".repeat(20));
        Adapter wrappedPrinter = new Adapter(printer);
        wrappedPrinter.fancyPrint();
    }
}
