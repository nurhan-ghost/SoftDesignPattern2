package Assignment2.AbstractFactory;

class ItalianCuisineFactory implements CuisineFactory {
    @Override
    public MainDish createMainDish() {
        return new Pasta();
    }

    @Override
    public Dessert createDessert() {
        return new Tiramisu();
    }
}
