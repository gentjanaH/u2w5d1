package gentjanahani.u2w5d1.entities;

public class PizzaSalami extends ElementiMenu {



    public PizzaSalami(){

        super("salami",1160 , 5.99);


    }

    @Override
    public void printInfo() {
        System.out.println(getName() + " - " +
                getCalories() +" kcal - € " +
                getPrice());
    }
}
