package src.Toaster;

import src.Command.Command;

public class WellToastedBread implements Command {

    Toaster toaster;

    public WellToastedBread (Toaster toaster){
        this.toaster = toaster;
    }

    @Override
    public void execute() {
        toaster.WellToastedBread();
    }
    
}
