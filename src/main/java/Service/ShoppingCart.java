package Service;

import model.Food;
import model.Discountable;
public class ShoppingCart {
    private Food[] items;
    public ShoppingCart(Food[] items){
        this.items = items;
    }

    public double getTotalPriceWithoutDiscount(){
        double sum = 0.0;
        for (Food item:items) {
                sum += item.getAmount() * item.getPrice();
        }
        return sum;
    }
    public double getTotalPriceWithDiscount(){
        double sum = 0.0;
        for (Food item:items){
                double begin = item.getAmount() * item.getPrice();
                double discount = 0.0;
                if (item instanceof Discountable) {
                    Discountable d = (Discountable) item;
                    discount = d.getDiscount();
                }
                double withDiscount = begin * (1 - discount / 100.0);
                sum += withDiscount;
        }
        return sum;
    }
    public double getVegetarianTotalPrice(){
        double sum = 0.0;
        for (Food item:items){
            if (item.isVegetarian()){
                sum += item.getAmount() * item.getPrice();
            }
        }
        return sum;
    }
}
