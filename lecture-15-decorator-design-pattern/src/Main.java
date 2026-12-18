import component.FarmhousePizza;
import component.MargaritaPizza;
import component.Pizza;

import decorator.CheeseTopping;
import decorator.JalapenoTopping;
import decorator.OnionTopping;
import decorator.PineappleTopping;

public class Main {

    public static void main(String[] args) {

        // ==============================
        // PIZZA 1: Farmhouse + Cheese
        // ==============================

        System.out.println("========== PIZZA 1 ==========");

        Pizza pizza1 = new FarmhousePizza();

        pizza1 = new CheeseTopping(pizza1);

        System.out.println("Description: " + pizza1.getDescription());
        System.out.println("Total Cost : Rs. " + pizza1.getCost());

        System.out.println();


        // ==============================
        // PIZZA 2: Margarita + Onion
        // ==============================

        System.out.println("========== PIZZA 2 ==========");

        Pizza pizza2 = new MargaritaPizza();

        pizza2 = new OnionTopping(pizza2);

        System.out.println("Description: " + pizza2.getDescription());
        System.out.println("Total Cost : Rs. " + pizza2.getCost());

        System.out.println();


        // ==============================
        // PIZZA 3: Farmhouse + Cheese + Jalapeno
        // ==============================

        System.out.println("========== PIZZA 3 ==========");

        Pizza pizza3 = new FarmhousePizza();

        pizza3 = new CheeseTopping(pizza3);
        pizza3 = new JalapenoTopping(pizza3);

        System.out.println("Description: " + pizza3.getDescription());
        System.out.println("Total Cost : Rs. " + pizza3.getCost());

        System.out.println();


        // ==============================
        // PIZZA 4: Margarita + All Toppings
        // ==============================

        System.out.println("========== PIZZA 4 ==========");

        Pizza pizza4 = new MargaritaPizza();

        pizza4 = new OnionTopping(pizza4);
        pizza4 = new CheeseTopping(pizza4);
        pizza4 = new JalapenoTopping(pizza4);
        pizza4 = new PineappleTopping(pizza4);

        System.out.println("Description: " + pizza4.getDescription());
        System.out.println("Total Cost : Rs. " + pizza4.getCost());

        System.out.println();
        System.out.println("========== ALL ORDERS COMPLETED ==========");
    }
}