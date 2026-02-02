package gentjanahani.u2w5d1.entities;

public class PizzaMargherita extends ElementiMenu {


    public PizzaMargherita(){

        super("margherita", 1104, 4.99);


    }

    @Override
    public void printInfo() {
        System.out.println(getName() + " - " +
                getCalories() +" kcal - € " +
                getPrice());
    }
}
