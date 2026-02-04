import java.util.List;

public interface PC {
    List<String> getComponents();

    int getCost();

    default String showComponentsAndCost() {
        return "Components: " + getComponents() + " Cost: " + getCost();
    }
}
