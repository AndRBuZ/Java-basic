import java.util.ArrayList;
import java.util.List;

public class BasePC implements PC {
    private int cost = 500;
    private ArrayList<String> components = new ArrayList<>(List.of("Processor", "RAM", "Motherboard"));

    @Override
    public List<String> getComponents() {
        return components;
    }

    @Override
    public int getCost() {
        return cost;
    }
}
