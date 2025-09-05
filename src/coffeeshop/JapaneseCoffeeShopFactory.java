package coffeeshop;

public class JapaneseCoffeeShopFactory implements CoffeeShopFactory {
    @Override
    public Drink createDrink() {
        return new GreenTea();
    }

    @Override
    public Dessert createDessert() {
        return new Mochi();
    }
}
