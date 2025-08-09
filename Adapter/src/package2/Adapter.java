package package2;

public class Adapter implements NewPrinter{

    private OldPrinter printer;

    public Adapter(OldPrinter printer) {
        this.printer = printer;
    }

    @Override
    public void fancyPrint() {
        printer.oldPrint();
    }
}
