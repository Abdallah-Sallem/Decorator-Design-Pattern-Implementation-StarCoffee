package tn.enis.decorator;


import tn.enis.beverage.Beverage;

public class Pine extends CondDecorator {

    public Pine(Beverage beverage) {
        super(beverage, " + pine", 400f);
    }

}
