package blueocn;

import java.util.ArrayList;

public class ExtraCheesePizza implements Pizza {

    private final Pizza pizza;
    private ArrayList toppings;

    public ExtraCheesePizza(Pizza pizza) {
        this.pizza = pizza;
        this.toppings = pizza.getToppings();
        this.toppings.add("extra cheese");
    }

    @Override
    public ArrayList getToppings() {
        return toppings;
    }

    @Override
    public String getName() {
        return pizza.getName();
    }
}
