package Assignment2.AbstractFactory;

public class Restaurant {
    public static void main(String[] args) {
        CuisineFactory italianFactory = new ItalianCuisineFactory();
        MainDish italianDish = italianFactory.createMainDish();
        Dessert italianDessert = italianFactory.createDessert();
        italianDish.serve();
        italianDessert.serve();

        CuisineFactory japaneseFactory = new JapaneseCuisineFactory();
        MainDish japaneseDish = japaneseFactory.createMainDish();
        Dessert japaneseDessert = japaneseFactory.createDessert();
        japaneseDish.serve();
        japaneseDessert.serve();
    }
}
