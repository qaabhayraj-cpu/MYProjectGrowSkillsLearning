package MyAssignment;

class Product {
    int productId;
    String productName;
    double price;

    Product() {
        System.out.println("Product Created");
    }

    Product(int id, String name, double price) {
        this.productId = id;
        this.productName = name;
        this.price = price;
    }

    void displayProduct() {
        System.out.println(productId + " " + productName + " " + price);
    }
}

public class ConstructorOverloading {
    public static void main(String[] args) {
        Product p1 = new Product();
        Product p2 = new Product(1, "Laptop", 60000);

        p2.displayProduct();
    }
}