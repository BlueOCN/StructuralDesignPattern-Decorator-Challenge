package blueocn;

public class Main {

  public static void main(String[] args) {
    // Pizzas
    order(new PizzaMargherita());
    order(new PizzaHawaiian());
    order(new PizzaPepperoni());

    // With Extra Cheese Decorator
    order(new ExtraCheesePizza(new PizzaMargherita()));
    order(new ExtraCheesePizza(new PizzaHawaiian()));
    order(new ExtraCheesePizza(new PizzaPepperoni()));
  }

  public static void order(Pizza pizza) {
    System.out.println("You have ordered a " + pizza.getName() +
        " pizza. The toppings are " + pizza.getToppings() + ".");
  }

}
