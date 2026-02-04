import java.util.ArrayList;
import java.util.List;

public class GPUDecorator extends PCModifierDecorator{
    public GPUDecorator(PC pc) {
        super(pc);
    }

    @Override
    public List<String> getComponents() {
        ArrayList<String> components = new ArrayList<>(pc.getComponents());
        components.add("SSD");
        return components;
    }

    @Override
    public int getCost() {
        return pc.getCost() + 900;
    }
}
