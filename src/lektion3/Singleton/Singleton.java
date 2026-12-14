package lektion3.Singleton;

public class Singleton {
    private static Singleton instance = new Singleton("Hej");
    //private static volatile Singleton instance;
    private String data;

    private Singleton(String data) {
        this.data = "Hej";
    }

    public static Singleton getInstance() {
        return instance;
    }

    public static Singleton getInstance(String data) {
        Singleton result = instance;

        if(result == null ) {
            synchronized (Singleton.class) {
                result = instance;
                if (result == null) {
                    instance = result = new Singleton(data);
                }
            }
        }
        return result;
    }
}
