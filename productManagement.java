class Product {
    private int productId;
    private String productName;
    private double price;

    Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    void displayDetails() {
        System.out.println(productId);
        System.out.println(productName);
        System.out.println(price);
    }

    public static void main(String[] args) {
        Product p = new Product(201, "Laptop", 45000);
        p.displayDetails();
    }
}