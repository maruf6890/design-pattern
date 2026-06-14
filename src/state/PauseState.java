package state;

public class PauseState implements  States {

  public void play(MediaPlayer player) {
    System.out.println("Playting  state");
    player.setState(new PlayState());
  }
  public void pause(MediaPlayer player) {
    System.out.println("Pausing the video");
    player.setState(new PauseState());
  }
  public void stop(MediaPlayer player) {
    System.out.println("Stopping the video");
    player.setState(new StoppedState());
  }

}
