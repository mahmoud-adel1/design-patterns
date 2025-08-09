package package1;

public class Main {
    public static void main(String[] args) {
        NozhaTower nozhaTower = new NozhaTower("Nozha Tower");
        AirBus airBus = new AirBus(nozhaTower);
        Boeing boeing = new Boeing(nozhaTower);

        airBus.requestLanding();
        boeing.requestLanding();

        airBus.notifySuccess();

        boeing.requestLanding();


    }
}
