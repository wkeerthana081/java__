abstract class Product {
    int productId;
    String productName;
    double price;

    Product(int id, String name, double price) {
        productId = id;
        productName = name;
        this.price = price;
    }

    abstract double calculateDiscount();
}

class Electronics extends Product {

    Electronics(int id, String name, double price) {
        super(id, name, price);
    }

    double calculateDiscount() {
        return price * 0.10;
    }

    public static void main(String[] args) {
        Electronics e = new Electronics(201, "Laptop", 50000);

        double discount = e.calculateDiscount();
        double finalPrice = e.price - discount;

        System.out.println("Original Price: " + e.price);
        System.out.println("Discount: " + discount);
        System.out.println("Final Price: " + finalPrice);
    }
}