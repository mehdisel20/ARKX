abstract class AudioPlayer implements Playable {
    private int volume;

    public AudioPlayer(){
        this.volume = 50;
    }

    public void increaseVolume() {
        if (volume < 100) {
            volume += 10;
            System.out.println("Volume increased to: " + volume);
        } else {
            System.out.println("Max volume reached !");
        }
    }

    public void decreasedVolume() {
        if (volume > 0) {
            volume -= 10;
            System.out.println("Volume decreased to: " + volume);
        } else {
            System.out.println(" Max volume reached ! ");
        }
    }

    public int getVolume() {
        return volume;
    }

    public abstract void play();
    public abstract void pause();
    public abstract void stop();
}
