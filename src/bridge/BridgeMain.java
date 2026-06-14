package bridge;

public class BridgeMain {
    public static void main(String[] args) {
        Box redBox = new SquireBox(new RedColor());
        Box greenBox = new SquireBox(new GreenColor());

        redBox.draw();
        greenBox.draw();
    }
}
