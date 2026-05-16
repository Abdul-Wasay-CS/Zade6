import java.io.*;
import zade6.Electronic;
public class Order implements Serializable {
    private static final long serialVersionUID = 1L;
    private String orderId;
    private String customerId;
    private Electronic product;
    private int quantity;

    public Order(String orderId, String customerId, Electronic product, int quantity) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.product = product;
        this.quantity = quantity;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }
    public Electronic getProduct() {
        return product;
    }
    

}
