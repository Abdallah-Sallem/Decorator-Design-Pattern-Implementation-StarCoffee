package tn.enis.test;

import tn.enis.beverage.Beverage;
import tn.enis.beverage.Tea;
import tn.enis.decorator.Mint;
import tn.enis.decorator.Pine;

public class Main {
    public static void main(String[] args) {
        Beverage b=new Tea();
        b=new Mint(b);
        b=new Pine(b);

        System.out.println("Description: "+b.getDescription());
        System.out.println("Total Cost: "+b.cost());
    }
}
