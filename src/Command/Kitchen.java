package src.Command;

import java.util.ArrayList;

public class Kitchen {

    // Array for orders.
    ArrayList<Command> orders = new ArrayList<>();
    
    public Kitchen () {
    }

    // Add orders on the list.
    public void addOrder(Command command){
        orders.add(command);
    }

    // Process the orders.
    public void processOrders(){
        for(Command c : orders){
            c.execute();
        }
        orders.clear();
    }

    // Remove orders from the list.
    public void cancelOrder(int index){
    if(index >= 0 && index < orders.size()){
        orders.remove(index);
        }
    }

    // Modify orders.
    public void modifyOrder(int index, Command newCommand){
    if(index >= 0 && index < orders.size()){
        orders.set(index, newCommand);
        }
    }
}
