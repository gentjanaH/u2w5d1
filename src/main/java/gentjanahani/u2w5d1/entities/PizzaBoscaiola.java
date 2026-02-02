package gentjanahani.u2w5d1.entities;

public class PizzaBoscaiola extends Pizzas{
    public PizzaBoscaiola(String name, int calories, double price) {
        super(name, calories, price);
    }

    @Override
    public void printInfo() {
        System.out.println(getName() + " - " +
                getCalories() +" kcal - € " +
                getPrice());
    }


}
