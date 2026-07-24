package main;
import com.mycompany.mango.Mango;
public class Main {
    

    public static void main(String[] args) {
        Mango mango = new Mango("Yellow", 10, "Mango", 5);
        System.out.println(mango.describe());
        System.out.println("Taste: " + mango.getTaste());
        System.out.println("Type: " + mango.getType());
        System.out.println("Count: " + mango.getCount());
    }
}
