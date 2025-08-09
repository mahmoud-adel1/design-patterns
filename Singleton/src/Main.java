public class Main {

    public static void main(String[] args) {
        Singleton singletonX = Singleton.getInstance();
        Singleton singletonY = Singleton.getInstance();
        Singleton singletonZ = Singleton.getInstance();

        System.out.println(singletonX.hashCode());
        System.out.println(singletonY.hashCode());
        System.out.println(singletonZ.hashCode());
    }
}