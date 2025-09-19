package Assignment2.Factory;

public class MusicApp {
    public static void main(String[] args) {
        MusicFactory popFactory = new PopTrackFactory();
        MusicTrack pop = popFactory.createTrack();
        pop.play();

        MusicFactory rockFactory = new RockTrackFactory();
        MusicTrack rock = rockFactory.createTrack();
        rock.play();

        MusicFactory jazzFactory = new JazzTrackFactory();
        MusicTrack jazz = jazzFactory.createTrack();
        jazz.play();
    }
}
