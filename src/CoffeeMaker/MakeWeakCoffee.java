package src.CoffeeMaker;

import src.Command.Command;

public class MakeWeakCoffee implements Command {

    CoffeeMaker coffeeMaker;

    public MakeWeakCoffee (CoffeeMaker coffeeMaker){
        this.coffeeMaker = coffeeMaker;
    }

    @Override
    public void execute() {
        coffeeMaker.makeWeakCoffee();
    }
    
}
