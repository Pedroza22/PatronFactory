package coffeeshop;

public class ColombianCoffeeShopFactory implements CoffeeShopFactory {
    @Override
    public Drink createDrink() {
        return new ColombianCoffee();
    }

    @Override
    public Dessert createDessert() {
        return new Arequipe();
    }
}
