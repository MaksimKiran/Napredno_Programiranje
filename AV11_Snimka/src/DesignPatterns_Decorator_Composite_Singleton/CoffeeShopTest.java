package DesignPatterns_Decorator_Composite_Singleton;

interface Beverage {
    double getPrice();
    String getDescription();
}

abstract class BeverageDecorator implements Beverage {
    Beverage wrappedbeverage;

    public BeverageDecorator(Beverage wrappedbeverage) {
        this.wrappedbeverage = wrappedbeverage;
    }
}

class MilkDecorator extends BeverageDecorator {
    public MilkDecorator(Beverage wrappedbeverage) {
        super(wrappedbeverage);
    }

    @Override
    public double getPrice() {
        return wrappedbeverage.getPrice() + 20;
    }

    @Override
    public String getDescription() {
        String wrappedBeverageDesc = wrappedbeverage.getDescription();
        if (wrappedBeverageDesc.contains("with")) {
            return wrappedBeverageDesc + ", milk";
        } else {
            return wrappedBeverageDesc + " with milk";
        }
    }
}

class CreamDecorator extends BeverageDecorator {
    public CreamDecorator(Beverage wrappedbeverage) {
        super(wrappedbeverage);
    }

    @Override
    public double getPrice() {
        return wrappedbeverage.getPrice() + 15;
    }

    @Override
    public String getDescription() {
        String wrappedBeverageDesc = wrappedbeverage.getDescription();
        if (wrappedBeverageDesc.contains("with")) {
            return wrappedBeverageDesc + ", cream";
        } else {
            return wrappedBeverageDesc + " with cream";
        }
    }
}

class Espresso implements Beverage {
    boolean doubleShot;

    public Espresso(boolean doubleShot) {
        this.doubleShot = doubleShot;
    }

    @Override
    public double getPrice() {
        return doubleShot ? 80 : 40;
    }

    @Override
    public String getDescription() {
        return doubleShot ? "Double espresso" : "Espresso";
    }
}

class BrewCoffee implements Beverage {

    @Override
    public double getPrice() {
        return 50;
    }

    @Override
    public String getDescription() {
        return "Brew coffee";
    }
}

public class CoffeeShopTest {
    public static void main(String[] args) {
//        Beverage coffee = new Espresso(true);
//        Beverage withMilk = new MilkDecorator(coffee);
//        Beverage finalBeverage = new CreamDecorator(withMilk);

        Beverage finalBeverage = new CreamDecorator(new MilkDecorator(new Espresso(true)));

        System.out.println(finalBeverage.getDescription());
        System.out.println(finalBeverage.getPrice());
    }
}
