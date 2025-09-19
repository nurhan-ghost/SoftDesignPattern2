package Assignment2.Factory;

class JazzTrackFactory implements MusicFactory {
    @Override
    public MusicTrack createTrack() {
        return new JazzTrack();
    }
}
