package state;

public class PlayState implements  States {

  public void play(MediaPlayer player) {
    System.out.println("Already in play state");
  }
  public void pause(MediaPlayer player) {
    System.out.println("Pausing the video");
    player.setState(new PauseState());
  }
  public void stop( MediaPlayer player) {
    System.out.println("Stopping the video");
    player.setState(new StoppedState());
  }
}
