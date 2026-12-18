package decorator;

import component.Pizza;

public class CheeseTopping extends ToppingsDecorator{

    public CheeseTopping(Pizza pizza) {
        super(pizza);
    }


    @Override
    public String getDescription(){
        return super.getDescription()+"with Cheese";
    }

    @Override
    public int getCost(){
        return super.getCost()+40;
    }

}
