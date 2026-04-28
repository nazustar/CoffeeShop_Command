package src.Command;

import java.util.ArrayList;

// This class was added for add all the items of an orden in one class.

public class Order implements Command {

    ArrayList<Command> items;

    public Order(ArrayList<Command> items){
        this.items = items;
    }

    @Override
    public void execute() {
        System.out.println("Preparing order...");

        // This command will execute all the items of the order.
        for(Command c : items){
            c.execute();
        }

        System.out.println("Order ready!");
    }
}