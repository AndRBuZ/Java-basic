import java.util.ArrayList;

public class Pizza {
    private final int size;
    private final String dough;
    private final String sauce;
    private final boolean cheeseRim;
    private final ArrayList<String> toppings;

    private Pizza(PizzaBuilder builder) {
        this.size = builder.size;
        this.dough = builder.dough;
        this.sauce = builder.sauce;
        this.cheeseRim = builder.cheeseRim;
        this.toppings = builder.toppings;
    }

    public int getSize() {
        return size;
    }

    public String getDough() {
        return dough;
    }

    public String getSauce() {
        return sauce;
    }

    public boolean isCheeseRim() {
        return cheeseRim;
    }

    public ArrayList<String> getToppings() {
        return toppings;
    }

    public static class PizzaBuilder {
        private int size;
        private String dough;
        private String sauce;
        private boolean cheeseRim;
        private ArrayList<String> toppings;

        public PizzaBuilder(int size) {
            this.size = size;
        }

        public PizzaBuilder setDough(String dough) {
            this.dough = dough;
            return this;
        }

        public PizzaBuilder setSauce(String sauce) {
            this.sauce = sauce;
            return this;
        }

        public PizzaBuilder set(boolean cheeseRim) {
            this.cheeseRim = cheeseRim;
            return this;
        }

        public PizzaBuilder setToppings(ArrayList<String> toppings) {
            this.toppings = toppings;
            return this;
        }

        public Pizza build() {
            return new Pizza(this);
        }
    }
}
