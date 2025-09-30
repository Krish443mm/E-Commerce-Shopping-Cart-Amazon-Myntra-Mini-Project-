import java.util.*;
class Product {
    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public double getTotalPrice() {
        return price * quantity;
    }
}

abstract class Discount {
    public abstract double applyDiscount(double total, List<Product> products);
}

class FestiveDiscount extends Discount {
    @Override
    public double applyDiscount(double total, List<Product> products) {
        return total * 0.90; 
    }
}

class BulkDiscount extends Discount {
    @Override
    public double applyDiscount(double total, List<Product> products) {
        
        for (Product p : products) {
            if (p.getQuantity() > 5) {
                return total * 0.80;
            }
        }
        return total; 
    }
}

interface Payment {
    void pay(double amount);
}

class CashPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Total Amount Payable: ₹" + String.format("%.2f", amount));
    }
}

public class SmartCartByVirat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> cart = new ArrayList<>();

        System.out.print("Enter number of products: ");
        int n = sc.nextInt();
        sc.nextLine(); 

        double total = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Enter Product Name, Price, Quantity: ");
            String name = sc.next();
            double price = sc.nextDouble();
            int qty = sc.nextInt();
            cart.add(new Product(name, price, qty));
        }

        System.out.print("Enter Discount Type (festive or bulk): ");
        String type = sc.next().trim().toLowerCase();

        for (Product p : cart) {
            total += p.getTotalPrice();
        }

        Discount discount;
        if (type.equals("festive")) {
            discount = new FestiveDiscount();
        } else if (type.equals("bulk")) {
            discount = new BulkDiscount();
        } else {
            System.out.println("Invalid discount type! No discount applied.");
            discount = new Discount() {
                @Override
                public double applyDiscount(double total, List<Product> products) {
                    return total;
                }
            };
        }

        double finalAmount = discount.applyDiscount(total, cart);

        System.out.println("\n--- Shopping Cart Details ---");
        for (Product p : cart) {
            System.out.println("Product: " + p.getName() +
                    ", Price: " + p.getPrice() +
                    ", Quantity: " + p.getQuantity());
        }

        Payment payment = new CashPayment();
        payment.pay(finalAmount);

        sc.close();
    }
}
