package src.Command;

public class Kitchen {

    Command slot;
    
    public Kitchen () {
    }

    public void setOrder(Command command){
        slot = command;
    }

    public void requestOrder(){
        slot.execute();
    }
}
