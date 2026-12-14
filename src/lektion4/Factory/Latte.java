package lektion4.Factory;

public class Latte implements Coffee{
    @Override
    public void prepare(){
        System.out.println("Prepare latte...");
    }
}
