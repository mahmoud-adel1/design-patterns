package package2;

//Adaptee
public class Printer implements OldPrinter{


    @Override
    public void oldPrint() {
        System.out.println("Printing in old way");
    }
}
