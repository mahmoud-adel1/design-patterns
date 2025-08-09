package package2;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Product product = new Product("Phone");

        Person khalid = new Person("Khalid");
        Person ali = new Person("Ali");
        Person sayed = new Person("Sayed");

        product.add(khalid);
        product.add(ali);
        product.add(sayed);

        for (int i = 0; i < 5; i++) {
            if (i == 2) {
                product.remove(sayed);
            }
            boolean state = i % 2 == 0;
            product.setState(state);
            System.out.println("-".repeat(50));
            Thread.sleep(1000);
        }
    }
}
