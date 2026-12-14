package lektion4.Factory;

public class CoffeeFactory {
    public Coffee createCoffee(String type){
        if(type.equalsIgnoreCase("espresso")){
            return new Espresso();
        }
        if(type.equalsIgnoreCase("latte")){
            return new Latte();
        }
        if(type.equalsIgnoreCase("cappuchino")){
            return new Cappuchino();
        }
        return null;
    }
}
