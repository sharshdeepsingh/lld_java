package decorator;

import component.Pizza;

public class JalapenoTopping extends ToppingsDecorator{

    public JalapenoTopping(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription(){
       return super.getDescription()+"with Jalapeno";
    }

    @Override
    public int getCost(){
        return super.getCost()+30;
    }
}
