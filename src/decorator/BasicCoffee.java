package decorator;

public class BasicCoffee implements Coffee {
    @Override
    public void getDescription() {
        System.out.println("Basic Coffee");
    }

    @Override
    public double getCost() {
        return 2.0;
    }
}
