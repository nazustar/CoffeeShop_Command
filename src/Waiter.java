package src;

import java.util.ArrayList;

import src.CoffeeMaker.CoffeeMaker;
import src.CoffeeMaker.MakeStrongCoffee;
import src.CoffeeMaker.MakeWeakCoffee;
import src.Command.Kitchen;
import src.Command.Order;
import src.Squeezer.SqueezeLemon;
import src.Squeezer.SqueezeOrange;
import src.Squeezer.Squeezer;
import src.Toaster.PoorlyToastedBread;
import src.Toaster.Toaster;
import src.Toaster.WellToastedBread;

public class Waiter {
    public static void main(String[] args) {
        Kitchen kitchen = new Kitchen();

        // Receivers.
        CoffeeMaker coffeeMaker = new CoffeeMaker();
        Squeezer squeezer = new Squeezer();
        Toaster toaster = new Toaster();

        // Commands.
        MakeStrongCoffee strongCoffee = new MakeStrongCoffee(coffeeMaker);
        MakeWeakCoffee weakCoffee = new MakeWeakCoffee(coffeeMaker);

        SqueezeLemon squeezeLemon = new SqueezeLemon(squeezer);
        SqueezeOrange squeezeOrange = new SqueezeOrange(squeezer);

        WellToastedBread toastedBread = new WellToastedBread(toaster);
        PoorlyToastedBread poorlyToasted = new PoorlyToastedBread(toaster);


        // Order list.

        System.out.println("----ORDER 1----");
        System.out.println("Client 1 wants a strong coffee and well toasted bread.");

        ArrayList<src.Command.Command> order1 = new ArrayList<>();
        order1.add(strongCoffee);
        order1.add(toastedBread);

        kitchen.addOrder(new Order(order1));

        System.out.println("----ORDER 2----");
        System.out.println("Client 2 wants a poorly toasted bread and lemon juice.");

        ArrayList<src.Command.Command> order2 = new ArrayList<>();
        order2.add(poorlyToasted);
        order2.add(squeezeLemon);

        kitchen.addOrder(new Order(order2));

        System.out.println("----ORDER 3----");
        System.out.println("Client 3 wants a weak coffee, orange juice and a well toasted bread.");
        ArrayList<src.Command.Command> order3 = new ArrayList<>();

        order3.add(weakCoffee);
        order3.add(squeezeOrange);
        order3.add(toastedBread);

        kitchen.addOrder(new Order(order3));

        System.out.println("----MODIFYING ORDERS----");
        // Delete and order.
        // In this case delete is for order 2.
        System.out.println("Client 2 has cancelled their order.");
        kitchen.cancelOrder(1);

        // Modify an order.
        System.out.println("Client 1 has modified their order.");
        System.out.println("Client 1 wants a strong coffee and lemon juice.");
        ArrayList<src.Command.Command> modifiedOrder = new ArrayList<>();
        modifiedOrder.add(strongCoffee);
        modifiedOrder.add(squeezeLemon);

        kitchen.modifyOrder(0, new Order(modifiedOrder));

        System.out.println("----PROCESSING ORDERS----");
        kitchen.processOrders();
    }
}
