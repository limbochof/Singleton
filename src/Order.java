import java.util.*;

public class Order implements Cloneable {
    private List<Product> products = new ArrayList<>();
    private String deliveryMethod;

    public void addProduct(Product p) { products.add(p); }
    public void setDelivery(String d) { this.deliveryMethod = d; }

    @Override
    public Order clone() {
        try {
            Order clonedOrder = (Order) super.clone();
            clonedOrder.products = new ArrayList<>();
            for (Product p : this.products) {
                clonedOrder.addProduct((Product) p.clone());
            }
            return clonedOrder;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public void printSummary() {
        System.out.println("Order [" + deliveryMethod + "] Items: " + products.size());
    }
}