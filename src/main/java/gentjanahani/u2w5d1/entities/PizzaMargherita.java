package gentjanahani.u2w5d1.entities;

public class PizzaMargherita extends Pizzas{


    public PizzaMargherita(String name,  int calories, double price){

        super(name, calories, price);


    }

    @Override
    public void printInfo() {
        System.out.println(getName() + " - " +
                getCalories() +" kcal - € " +
                getPrice());
    }
}
