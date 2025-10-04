## Java Design Patterns: Structural

---

# Decorator Challenge
Let's have a look at our next challenge. This challenge is to refactor a pizza ordering app. The app has a interface called Pizza which defines two methods called Get Toppings and Get A Name. There are then three classes that implement pizza, called Pizza Hawaiian, Pizza Margherita and Pizza Peperoni. Each of these classes adds toppings to the list in the constructor. For example, in the Pizza Peperoni class, in the constructor I'm adding cheese, tomato and pepperoni. 

In the main class, there is a method called Order, that takes a pizza as an argument. This prints out what pizza you've ordered, and what the toppings are. In the main method, three orders are placed, one for a Margherita Pizza, one for a Hawaiian Pizza, and one for a Pepperoni Pizza. If I run the app, I can see it print out of the console, the pizzas that I've ordered. It shows me that I've ordered a Margherita, a Hawaiian and a Pepperoni Pizza, and for each one it tells me what the toppings are. In this challenge you need to add a decorator class for adding a topping of extra cheese. Customers should be able to order any of these three pizzas, but have topping of extra cheese to. Good luck and have fun.
