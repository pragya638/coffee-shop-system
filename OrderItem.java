import java.util.ArrayList;
public class OrderItem {
    private Coffee coffee;
    private int quantity;

    public OrderItem(Coffee coffee, int quantity) {
        this.coffee = coffee;
        this.setQuantity(quantity);
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        
    }

    public Coffee getCoffee() {
        return coffee;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return coffee.getPrice() * getQuantity();
    }
    
    
}
