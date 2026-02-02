package gentjanahani.u2w5d1.entities;

public class PizzaHawai extends ElementiMenu {
    public PizzaHawai() {
        super("hawaiian", 1024, 6.49);
    }

    @Override
    public void printInfo() {
        System.out.println(getName() + " - " +
                getCalories() +" kcal - € " +
                getPrice());
    }


}
