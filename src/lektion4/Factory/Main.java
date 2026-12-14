package lektion4.Factory;

public class Main {
    public static void main(String[] args) {
        CoffeeFactory factory = new CoffeeFactory();

        Coffee coffee1 = factory.createCoffee("espresso");
        coffee1.prepare();
        Coffee coffee2 = factory.createCoffee("latte");
        coffee2.prepare();
        Coffee coffee3 = factory.createCoffee("cappuchino");
        coffee3.prepare();

    }
}
