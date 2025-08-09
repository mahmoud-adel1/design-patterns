package package1;

import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    private static DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Product laptop = new Product(1, "Laptop", 20000, 20);
        Product keyboard = new Product(2, "Keyboard", 300, 50);
        Product mouse = new Product(3, "Mouse", 150, 70);

        while (true) {

            Order order = new Order();
            CommandInvoker commandInvoker = new CommandInvoker();

            while (true) {
                System.out.println("Select one of the below commands: ");
                System.out.println("1. Add Laptop");
                System.out.println("2. Add Keyboard");
                System.out.println("3. Add Mouse");
                System.out.println("4. Add Macro");
                System.out.println("5. Replay Macro");
                System.out.println("4. Process & Exit");

                int id = new Scanner(System.in).nextInt();
                Product selectedProduct = null;

                if (id == 1) {
                    commandInvoker.addCommand(new AddProductCommand(order, laptop, 1));
                    commandInvoker.addCommand(new AddStockCommand(laptop, -1));
                } else if (id == 2) {
                    commandInvoker.addCommand(new AddProductCommand(order, keyboard, 1));
                    commandInvoker.addCommand(new AddStockCommand(keyboard, -1));
                } else if (id == 3) {
                    commandInvoker.addCommand(new AddProductCommand(order, mouse, 1));
                    commandInvoker.addCommand(new AddStockCommand(mouse, -1));
                } else if (id == 4) {
                    MacroStorage.createMacro(commandInvoker.getCommands());
                    commandInvoker.clearCommands();
                } else if (id == 5) {
                    ReplayMacro();
                } else {
                    int totalQuantity = 0;
                    double totalPrice = 0;
                    for (OrderLine orderLine : order.getLines()) {
                        totalQuantity += orderLine.getQuantity();
                        totalPrice += orderLine.getUnitPrice();
                    }
                    commandInvoker.executeCommands();
                    System.out.print("Order " + order.getId() + " created: ");
                    System.out.print("Quantity = " + totalQuantity + " ");
                    System.out.print("Total Price = " + totalPrice + "\n");
                    System.out.println("-".repeat(30));
                    break;

                }

            }
        }

    }

    private static void ReplayMacro() {
        System.out.println("Enter Macro ID");
        for (Macro macro : MacroStorage.getMacros()) {
            System.out.println(macro.getId() + " (Commands Count: " + macro.getCommands().size() +
                    ", Created At: " + macro.getLocalDateTime().format(dateTimeFormatter));
        }

        int macroId = scanner.nextInt();
        Macro selectedMacro = MacroStorage.getMacro(macroId);
        Order order = new Order();
        CommandInvoker commandInvoker = new CommandInvoker();
        for (Command command : selectedMacro.getCommands()) {
            if (command instanceof AddProductCommand) {
                ((AddProductCommand) command).setOrder(order);
            }
            commandInvoker.addCommand(command);
        }
        commandInvoker.executeCommands();
    }
}
