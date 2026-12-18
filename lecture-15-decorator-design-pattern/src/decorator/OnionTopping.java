package decorator;

import component.Pizza;

public class OnionTopping extends ToppingsDecorator {

    public OnionTopping(Pizza pizza){
        super(pizza);
    }
    @Override
    public String getDescription() {
        return "Onion Pizza";
    }

    @Override
    public int getCost() {
        return 100;
    }
}
