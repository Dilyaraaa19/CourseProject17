package Final;

import model.Apple;
import model.Food;
import Service.ShoppingCart;
import model.Meat;

public class Main {
    public static void main(String[] args){
        Food meat = new Meat(5,100);
        Food redApples = new Apple(10,50,"red");
        Food greenApples = new Apple(8,60,"green");

        Food[] items = {meat, redApples,greenApples};
        ShoppingCart cart = new ShoppingCart(items);

        System.out.println("Общая сумма товаров без скидок " + cart.getTotalPriceWithoutDiscount());
        System.out.println("Общая сумма товаров со скидкой " + cart.getTotalPriceWithDiscount());
        System.out.println("Общая сумма вегетарианских продуктов без скидки " + cart.getVegetarianTotalPrice());
    }
}
