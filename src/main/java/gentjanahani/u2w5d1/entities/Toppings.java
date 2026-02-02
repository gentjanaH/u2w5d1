package gentjanahani.u2w5d1.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString

public class Toppings extends ElementiMenu  {
    private String name;
    private int calories;
    private double price;

    public Toppings(String name, int calories, double price) {
        super(name, calories, price);
    }

    public void printInfo(){
        System.out.println(getName() + " - " +
                getCalories() +" kcal - € " +
                getPrice());
    };
};



