package decorator;

import component.Pizza;

public abstract class ToppingsDecorator implements Pizza {
    protected final Pizza pizza;

    public ToppingsDecorator(Pizza pizza){
        this.pizza=pizza;
    }

    public String getDescription(){
        return pizza.getDescription();
    }

    public int getCost(){
        return pizza.getCost();
    }
}
