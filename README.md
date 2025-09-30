🛒 SmartCartByVirat

A Java-based shopping cart system that demonstrates OOP concepts like encapsulation, abstraction, polymorphism, and interfaces.
The program allows customers to add products, apply discounts (festive/bulk), and calculate the final payable amount.

✨ Features

Encapsulation: Product details are private with getter methods.

Abstraction & Polymorphism: Discount is an abstract class with FestiveDiscount and BulkDiscount implementations.

Interface: Payment interface allows flexible payment methods.

Dynamic Discounting:

Festive Discount → 10% off total.

Bulk Discount → 20% off if any product quantity > 5.

User-friendly Input: Add multiple products, choose discount type, and view cart details.

💻 Technologies Used

Language: Java

Concepts: OOP (Encapsulation, Abstraction, Polymorphism, Interfaces), Collections (ArrayList).

⚡ How It Works

User enters:

Number of products.

Each product's name, price, and quantity.

User chooses a discount type:

festive → 10% off total.

bulk → 20% off if any product has quantity > 5.

Program displays:

Cart details (product name, price, quantity).

Final amount after discount.

🛠️ Installation & Run
1️⃣ Compile
javac SmartCartByVirat.java

2️⃣ Run
java SmartCartByVirat

🖥️ Sample Input/Output
✅ Example 1 (Festive Discount)
Enter number of products: 2
Enter Product Name, Price, Quantity: Shoes 2000 2
Enter Product Name, Price, Quantity: Watch 1500 1
Enter Discount Type (festive or bulk): festive

--- Shopping Cart Details ---
Product: Shoes, Price: 2000.0, Quantity: 2
Product: Watch, Price: 1500.0, Quantity: 1
Total Amount Payable: ₹4950.00


(Festive discount of 10% applied on total ₹5500)
