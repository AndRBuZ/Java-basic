import java.util.Map;

public class Main {
    public static int cakes(Map <String, Integer> recipe, Map<String, Integer> available) {
        Integer asd = 0;

        for (int i = 0; i < recipe.size(); i++) {
            asd = recipe.size();
        }

        return recipe.size();
    }

    public static void main(String[] args) {
        System.out.println(cakes(Map.of(
                "flour", 500,
                "sugar", 200,
                "eggs", 1),
                Map.of(
                "flour", 1200,
                "sugar", 1200,
                "eggs", 5,
                "milk", 200)));
    }
}