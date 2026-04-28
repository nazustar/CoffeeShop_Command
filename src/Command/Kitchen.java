package src.Command;

import java.util.ArrayList;

public class Kitchen {

    // Array for orders.
    ArrayList<Command> orders = new ArrayList<>();

    // Add orders on the list.
    public void addOrder(Command command){
        orders.add(command);
        System.out.println("Order added. Total: " + orders.size());
    }

    // Process the orders.
    public void processOrders(){
        // Int for counting the orders.
        int i = 1;

        for(Command c : orders){
            System.out.println("Processing order " + i + "...");
            c.execute();
            i++;
        }
        orders.clear();
    }

    // Remove orders from the list.
    public void cancelOrder(int index){
    if(index >= 0 && index < orders.size()){
        orders.remove(index);
        System.out.println("Order " + (index+1) + " has been cancelled.");
        }
    }

    // Modify orders.
    public void modifyOrder(int index, Command newCommand){
    if(index >= 0 && index < orders.size()){
        orders.set(index, newCommand);
        System.out.println("Order " + (index+1) + " has been modified.");
        }
    }
}
