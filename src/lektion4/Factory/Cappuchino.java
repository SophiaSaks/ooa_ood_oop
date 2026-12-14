package lektion4.Factory;

public class Cappuchino implements Coffee{
    @Override
    public void prepare(){
        System.out.println("Prepare cappuchino...");
    }
}
