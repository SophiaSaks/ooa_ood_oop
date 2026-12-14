package lektion3.SingletonCoffeeMachine;

public class Main {
    public static void main(String[] args) {
        CoffeeMachine maskin1 = CoffeeMachine.getInstance();

        CoffeeMachine maskin2 = CoffeeMachine.getInstance();

        CoffeeMachine maskin3 = CoffeeMachine.getInstance();

        System.out.println(maskin1 == maskin2);
        System.out.println(maskin2 == maskin3);
    }
}
