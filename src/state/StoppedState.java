package state;

public class StoppedState implements States {

  public void play(MediaPlayer player) {

    System.out.println("start playing the video");
    player.setState(new PlayState());
  }
  public void pause(MediaPlayer player) {
    System.out.println("need to play the video");
  }
  public void stop( MediaPlayer mediaPlayer) {
    System.out.println("already stopped the video");
  }
}
