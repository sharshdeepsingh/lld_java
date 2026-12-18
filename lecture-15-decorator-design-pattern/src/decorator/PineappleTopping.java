package decorator;

import component.Pizza;

public class PineappleTopping extends ToppingsDecorator {

    public PineappleTopping(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription(){
        return super.getDescription()+"with Pineapple";
    }

    @Override
    public int getCost(){
        return super.getCost()+50;
    }
}
