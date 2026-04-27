package src.Squeezer;

import src.Command.Command;

public class SqueezeOrange implements Command {

    Squeezer squeezer;

    public SqueezeOrange (Squeezer squeezer){
        this.squeezer = squeezer;
    }

    @Override
    public void execute() {
        squeezer.SqueezeOrange();
    }
    
}
