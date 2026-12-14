package lektion3.SingletonCoffeeMachine;

public class CoffeeMachine {
    private static CoffeeMachine instance = new CoffeeMachine();

    private CoffeeMachine(){
        System.out.println("Kaffemaskin skapades!");
    }

    public static CoffeeMachine getInstance(){
        return instance;
    }
}
