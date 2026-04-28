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

        // Recievers.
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

        System.out.println("----ORDEN 1----");
        ArrayList<src.Command.Command> order1 = new ArrayList<>();
        order1.add(strongCoffee);
        order1.add(toastedBread);

        kitchen.addOrder(new Order(order1));

        System.out.println("----ORDEN 2----");
        ArrayList<src.Command.Command> order2 = new ArrayList<>();
        order2.add(poorlyToasted);
        order2.add(squeezeLemon);

        kitchen.addOrder(new Order(order2));

        System.out.println("----ORDEN 3----");
        ArrayList<src.Command.Command> order3 = new ArrayList<>();
        order3.add(weakCoffee);
        order3.add(squeezeOrange);
        order3.add(toastedBread);

        kitchen.addOrder(new Order(order3));

        // Delete and order.
        kitchen.cancelOrder(1);

        // Modify an order.
        ArrayList<src.Command.Command> modifiedOrder = new ArrayList<>();
        modifiedOrder.add(strongCoffee);

        kitchen.modifyOrder(0, new Order(modifiedOrder));

        System.out.println("----PROCESANDO PEDIDOS----");
        kitchen.processOrders();
    }
}
