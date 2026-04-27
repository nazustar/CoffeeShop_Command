package src.Toaster;

import src.Command.Command;

public class PoorlyToastedBread implements Command {

    Toaster toaster;

    public PoorlyToastedBread (Toaster toaster){
        this.toaster = toaster;
    }

    @Override
    public void execute() {
        toaster.PoorlyToastedBread();
    }
    
}
