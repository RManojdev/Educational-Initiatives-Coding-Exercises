// Component interface
interface Coffee {
    double getCost();
    String getIngredients();
}

// Concrete Component
class SimpleCoffee implements Coffee {
    @Override
    public double getCost() {
        return 5.0;
    }

    @Override
    public String getIngredients() {
        return "Simple Coffee";
    }
}

// The Decorator abstract class
abstract class CoffeeDecorator implements Coffee {
    protected Coffee decoratedCoffee;

    public CoffeeDecorator(Coffee decoratedCoffee) {
        this.decoratedCoffee = decoratedCoffee;
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost();
    }

    @Override
    public String getIngredients() {
        return decoratedCoffee.getIngredients();
    }
}

// Concrete Decorator A
class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee decoratedCoffee) {
        super(decoratedCoffee);
    }

    @Override
    public double getCost() {
        return super.getCost() + 1.5;
    }

    @Override
    public String getIngredients() {
        return super.getIngredients() + ", Milk";
    }
}

// Concrete Decorator B
class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee decoratedCoffee) {
        super(decoratedCoffee);
    }

    @Override
    public double getCost() {
        return super.getCost() + 0.5;
    }

    @Override
    public String getIngredients() {
        return super.getIngredients() + ", Sugar";
    }
}

// Main class to demonstrate the pattern
public class DecoratorPattern {
    public static void main(String[] args) {
        // Order a simple coffee
        Coffee coffee = new SimpleCoffee();
        System.out.println("Order 1: " + coffee.getIngredients() + " | Cost: $" + coffee.getCost());

        // Decorate the coffee with Milk
        Coffee coffeeWithMilk = new MilkDecorator(new SimpleCoffee());
        System.out.println("Order 2: " + coffeeWithMilk.getIngredients() + " | Cost: $" + coffeeWithMilk.getCost());

        // Decorate a coffee with both Milk and Sugar
        Coffee coffeeWithMilkAndSugar = new SugarDecorator(new MilkDecorator(new SimpleCoffee()));
        System.out.println("Order 3: " + coffeeWithMilkAndSugar.getIngredients() + " | Cost: $" + coffeeWithMilkAndSugar.getCost());
    }
}