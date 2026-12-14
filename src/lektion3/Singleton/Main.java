package lektion3.Singleton;

public class Main {
     public static void main(String[] args){
          Singleton data = Singleton.getInstance();
          Singleton data2 = Singleton.getInstance();

          System.out.println(data);
          System.out.println(data2);
     }
}
