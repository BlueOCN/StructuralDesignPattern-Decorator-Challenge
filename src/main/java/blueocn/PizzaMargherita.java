package blueocn;

import java.util.ArrayList;

public class PizzaMargherita implements Pizza {

  private ArrayList toppings = new ArrayList<String>();
  private String name = "Margherita";

  public PizzaMargherita() {
    toppings.add("cheese");
    toppings.add("tomato");
  }


  public ArrayList getToppings() {
    return toppings;
  }

  public String getName() {
    return name;
  }

}
