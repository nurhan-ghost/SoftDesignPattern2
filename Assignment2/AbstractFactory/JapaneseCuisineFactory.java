package Assignment2.AbstractFactory;

class JapaneseCuisineFactory implements CuisineFactory {
    @Override
    public MainDish createMainDish() {
        return new Sushi();
    }

    @Override
    public Dessert createDessert() {
        return new Mochi();
    }
}
