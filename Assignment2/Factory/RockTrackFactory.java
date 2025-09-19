package Assignment2.Factory;

class RockTrackFactory implements MusicFactory {
    @Override
    public MusicTrack createTrack() {
        return new RockTrack();
    }
}
