package src.Squeezer;

import src.Command.Command;

public class SqueezeLemon implements Command {

    Squeezer squeezer;

    public SqueezeLemon (Squeezer squeezer){
        this.squeezer = squeezer;
    }

    @Override
    public void execute() {
        squeezer.SqueezeLemon();
    }
    
}
