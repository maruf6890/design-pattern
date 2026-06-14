package bridge;

public class SquireBox extends Box {
    public SquireBox(Color color) {
        super(color);
    }

    @Override
    void draw() {
        System.out.print("Squire box filled with color ");
        color.applyColor();
    }
}
