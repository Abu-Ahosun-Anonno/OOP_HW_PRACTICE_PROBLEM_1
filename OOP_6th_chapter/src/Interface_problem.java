import java.util.List;

class Product {
    public int id;
    public String productName;
    public double pricePerUnit;

    public Product(int id, String productName, double pricePerUnit) {
        this.id = id;
        this.productName = productName;
        this.pricePerUnit = pricePerUnit;
    }

    public double getPricePerUnit() { return pricePerUnit; }
    public void setPricePerUnit(double price) { this.pricePerUnit = price; }
}

class Customer {
    public int userId;
    public String name;
    public String phoneNo;

    public Customer(int userId, String name, String phoneNo) {
        this.userId = userId;
        this.name = name;
        this.phoneNo = phoneNo;
    }

    public void registerUser() {
        System.out.println("Registered: " + name);
    }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
}

class ShoppingCart {
    public int cartId;
    public int userId;
    public List<Product> productList;

    public ShoppingCart(int cartId, int userId, List<Product> productList) {
        this.cartId = cartId;
        this.userId = userId;
        this.productList = productList;
    }

    public void createCart() {
        System.out.println("Cart #" + cartId + " created");
    }

    public List<Product> getProductList() { return productList; }
    public void setProductList(List<Product> list) { this.productList = list; }
}

class Payment {
    public int paymentId;
    public double totalAmount;
    public String status = "Pending";

    public Payment(int paymentId) {
        this.paymentId = paymentId;
    }

    public double calculatePrice(ShoppingCart cart) {
        for (Product p : cart.getProductList()) {
            totalAmount += p.getPricePerUnit();
        }
        return totalAmount;
    }

    public void makePayment() {
        status = "Paid";
        System.out.println("Paid $" + totalAmount);
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

public class Interface_problem {
    public static void main(String[] args) {
        Customer c = new Customer(101, "Ahosun", "01712345678");
        c.registerUser();

        List<Product> items = List.of(
                new Product(1, "Laptop", 850.0),
                new Product(2, "Mouse", 25.0)
        );

        ShoppingCart cart = new ShoppingCart(501, c.getUserId(), items);
        cart.createCart();

        Payment pay = new Payment(9001);
        pay.calculatePrice(cart);
        pay.makePayment();
    }
}
