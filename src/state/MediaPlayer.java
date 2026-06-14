package state;

public class MediaPlayer {
    States states;
    public MediaPlayer() {
        states = new StoppedState();
    }
    public void setState(States states) {
        this.states = states;
    }
    public void ClickPlay() {
        states.play(this);
    }
    public void ClickStop() {
        states.stop(this);
    }
    public void ClickPasue() {
        states.pause(this);
    }
}
