package decorator;

public class DecoratorMaina{
    public static void main(String[] args) {
        Coffee coffee = new BasicCoffee();
        System.out.println("Cost: " + coffee.getCost());
        coffee.getDescription();

        CoffeeDecorator milkCoffee = new MilkCoffeDecorator(coffee);
        System.out.println("Cost: " + milkCoffee.getCost());
        milkCoffee.getDescription();

        SugarCoffee sugarCoffee  = new SugarCoffee(milkCoffee);
        sugarCoffee.getCost();
        sugarCoffee.getDescription();
    }
}
