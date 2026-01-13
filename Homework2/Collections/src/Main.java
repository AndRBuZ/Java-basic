import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> cars = new ArrayList<>();
        String[] carList = { "Volvo", "BMW", "Toyota", "Nissan", "Audi", "Ford", "Lada" };
        cars.addAll(carList);

        cars.add(5, "Lexus");
        System.out.println(cars);
    }
}
