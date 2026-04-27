package src;

import src.CoffeeMaker.CoffeeMaker;
import src.CoffeeMaker.MakeStrongCoffee;
import src.CoffeeMaker.MakeWeakCoffee;
import src.Command.Kitchen;
import src.Squeezer.SqueezeLemon;
import src.Squeezer.SqueezeOrange;
import src.Squeezer.Squeezer;
import src.Toaster.PoorlyToastedBread;
import src.Toaster.Toaster;
import src.Toaster.WellToastedBread;

public class App {
    public static void main(String[] args) {
        Kitchen kitchen = new Kitchen();

        // 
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


        // Orden 1...
        System.out.println("----ORDEN 1----");
        kitchen.setOrder(strongCoffee);
        kitchen.requestOrder();


        // Orden 2...
        System.out.println("----ORDEN 2----");
        kitchen.setOrder(poorlyToasted);
        kitchen.requestOrder();

        kitchen.setOrder(squeezeLemon);
        kitchen.requestOrder();

        // Orden 3.
        System.out.println("----ORDEN 4----");
        kitchen.setOrder(weakCoffee);
        kitchen.requestOrder();

        kitchen.setOrder(squeezeOrange);
        kitchen.requestOrder();

        kitchen.setOrder(toastedBread);
        kitchen.requestOrder();
    }
}
