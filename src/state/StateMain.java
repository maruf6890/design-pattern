package state;

import java.lang.management.MemoryUsage;

public class StateMain {
    public static void main(String[] args) {
        MediaPlayer m= new MediaPlayer();
        m.ClickPlay();
        m.ClickPlay();
        m.ClickPasue();
        m.ClickPlay();
    }
}
