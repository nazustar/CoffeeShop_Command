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
        for(Command c : items){
            c.execute();
        }
    }
}