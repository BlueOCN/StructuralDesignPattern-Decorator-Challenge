package blueocn;

import java.util.ArrayList;

public class PizzaHawaiian implements Pizza {

  private ArrayList toppings = new ArrayList<String>();
  private String name = "Hawaiiian";

  public PizzaHawaiian() {
    toppings.add("cheese");
    toppings.add("tomato");
    toppings.add("ham");
    toppings.add("pineapple");
  }


  public ArrayList getToppings() {
    return toppings;
  }

  public String getName() {
    return name;
  }

}
