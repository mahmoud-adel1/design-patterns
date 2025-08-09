public class HomeTheatreFacade {

    private TV tv;
    private SoundSystem soundSystem;
    private Lights lights;

    public HomeTheatreFacade() {
        tv = new TV();
        soundSystem = new SoundSystem();
        lights = new Lights();
    }

    public void watchMovie() {
        System.out.println("Getting ready to watch a movie");
        lights.dim();
        tv.turnOn();
        soundSystem.setVolume(10);
    }
}
