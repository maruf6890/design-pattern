package decorator;

public class SugarCoffee extends   CoffeeDecorator{

    public SugarCoffee(Coffee decoratedCoffee) {
        super(decoratedCoffee);
    }

    public void getDescription() {
        decoratedCoffee.getDescription();
        System.out.println("Adding sugar to the coffee");
    }

    public double getCost() {
        return decoratedCoffee.getCost() + 0.2;
    }
}
