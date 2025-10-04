package java20marks;


import java.util.Scanner;

class Product {
    int id;
    String name;
    double price;

    // Constructor
    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

public class ProductTest4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Product[] products = new Product[5];

        // Input details for 5 products
        for (int i = 0; i < products.length; i++) {
            System.out.println("\nEnter details for product " + (i + 1) + ":");

            System.out.print("Product ID: ");
            int id = sc.nextInt();
            sc.nextLine();  // Consume newline

            System.out.print("Product Name: ");
            String name = sc.nextLine();

            System.out.print("Product Price: ");
            double price = sc.nextDouble();

            products[i] = new Product(id, name, price);
        }

        // Find product with minimum price
        double minPrice = products[0].price;
        String minPriceProductName = products[0].name;

        for (int i = 1; i < products.length; i++) {
            if (products[i].price < minPrice) {
                minPrice = products[i].price;
                minPriceProductName = products[i].name;
            }
        }

        // Display the product name with minimum price
        System.out.println("\nProduct with the minimum price: " + minPriceProductName);

        sc.close();
    }
}
