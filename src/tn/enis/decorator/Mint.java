package tn.enis.decorator;

import tn.enis.beverage.Beverage;

public class Mint extends CondDecorator {
    public Mint(Beverage beverage) {
        super(beverage, " + Mint", 300f);
    }
}
