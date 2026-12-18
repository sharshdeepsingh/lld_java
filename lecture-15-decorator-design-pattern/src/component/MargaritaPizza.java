package component;

public class MargaritaPizza implements Pizza{
    @Override
    public String getDescription() {
        return "Margarita Pizza";
    }

    @Override
    public int getCost() {
        return 0;
    }
}
