package gentjanahani.u2w5d1.entities;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@AllArgsConstructor
public class Menu {
    private List<Pizzas> pizzas;
    private List<Toppings> toppings;
    private List<Drinks> drinks;

    public void printMenu(){
        System.out.println("----MENU' PIZZERIA-----");

        System.out.println("---PIZZE----");

        System.out.println("---TOPPINGS----");
        System.out.println("---DRINKS----");
    }
}
