package coffeeshop;

public class CoffeeShopDemo {
    public static void main(String[] args) {
        // Colombian Coffee Shop
        CoffeeShopFactory colombianShop = new ColombianCoffeeShopFactory();
        Drink colombianCoffee = colombianShop.createDrink();
        Dessert arequipe = colombianShop.createDessert();

        colombianCoffee.serve();
        arequipe.serve();

        System.out.println("----------------------------");

        // Japanese Coffee Shop
        CoffeeShopFactory japaneseShop = (CoffeeShopFactory) new JapaneseCoffeeShopFactory();
        Drink greenTea = japaneseShop.createDrink();
        Dessert mochi = japaneseShop.createDessert();

        greenTea.serve();
        mochi.serve();
    }
}
