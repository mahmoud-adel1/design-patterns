package package3;

import package3.abstraction.Application;
import package3.abstraction.MovieApp;
import package3.abstraction.PhotoApp;
import package3.implementor.Linux;
import package3.implementor.Windows;

public class Main {
    public static void main(String[] args) {
        Application photoApp = new PhotoApp("Gallery", new Windows());
        Application movieApp = new MovieApp("VLC", new Linux());
        photoApp.run();
        movieApp.run();
    }
}
