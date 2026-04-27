package src.CoffeeMaker;

import src.Command.Command;

public class MakeStrongCoffee implements Command {
    CoffeeMaker coffeeMaker;

    public MakeStrongCoffee (CoffeeMaker coffeeMaker){
        this.coffeeMaker = coffeeMaker;
    }

    @Override
    public void execute() {
        coffeeMaker.makeStrongCoffee();
    }
}
