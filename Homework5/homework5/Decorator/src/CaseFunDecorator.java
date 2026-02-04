import java.util.ArrayList;
import java.util.List;

public class CaseFunDecorator extends PCModifierDecorator {
    public CaseFunDecorator(PC pc) {
        super(pc);
    }

    @Override
    public List<String> getComponents() {
        ArrayList<String> components = new ArrayList<>(pc.getComponents());
        components.add("CaseFun");
        return components;
    }

    @Override
    public int getCost() {
        return pc.getCost() + 50;
    }
}
