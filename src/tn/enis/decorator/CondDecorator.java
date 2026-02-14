package tn.enis.decorator;


import tn.enis.beverage.Beverage;

public abstract class CondDecorator extends Beverage {
    protected Beverage beverage;

    public CondDecorator(Beverage beverage, String condDescription, float condPrice) {
        super( condDescription,condPrice);
        this.beverage = beverage;

    }

    @Override
    public float cost() {
        return beverage.cost() + price;
    }

    @Override
    public String getDescription() {
            return beverage.getDescription() + description;
    }
}
