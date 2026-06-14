package decorator;

public class MilkCoffeDecorator extends CoffeeDecorator {

    public MilkCoffeDecorator(Coffee decoratedCoffee) {
        super(decoratedCoffee);
    }


    public void getDescription() {
        decoratedCoffee.getDescription();
        System.out.println("Adding milk to the coffee");
    }


    public double getCost() {
        return decoratedCoffee.getCost() + 0.5;
    }
}
