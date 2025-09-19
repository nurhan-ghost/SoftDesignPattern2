package Assignment2.Factory;

class PopTrackFactory implements MusicFactory {
    @Override
    public MusicTrack createTrack() {
        return new PopTrack();
    }
}