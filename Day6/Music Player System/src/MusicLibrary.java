import java.util.ArrayList;

public class MusicLibrary {
    private ArrayList<Playable> tracks = new ArrayList<>();

    public void addTrack(Playable track) {
        tracks.add(track);
        System.out.println(" Track added to library ");
    }

    public void listTrack() {
        System.out.println(" \n--- Music library --- ");
        for (int i = 0; i < tracks.size(); i++) {
            System.out.println((i + 1) + ". " + tracks.get(i).getClass().getSimpleName());
        }
    }

    public void playTrack(int index) {
        if (index >= 0 && index < tracks.size()){
            tracks.get(index).play();
        } else {
            System.out.println(" Invalid track number ");
        }
    }

    public void pauseTrack(int index) {
        if (index >= 0 && index < tracks.size()) {
            tracks.get(index).pause();
        } else {
            System.out.println(" Invalid track number ");
        }
    }

    public void stopTrack(int index) {
        if (index >= 0 && index < tracks.size()) {
            tracks.get(index).stop();
        } else {
            System.out.println(" Invalid track number ");
        }
    }
}
