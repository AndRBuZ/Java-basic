import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> toppings = new ArrayList<>(List.of("Mushrooms", "Olive"));

        Pizza myPizza = new Pizza.PizzaBuilder(20).set(true).setToppings(toppings).build();
        System.out.println(myPizza.getToppings());
        System.out.println(myPizza.getSize());
    }
}
