
class Product {
    String productName;
    double price;
    private int quantity;

    void addStock(int quantity) {
        if (quantity > 0) {
            this.quantity += quantity;
            System.out.println("Stock Added");
        }
    }

    void removeStock(int quantity) {
        if (quantity > 0 && quantity <= this.quantity) {
            this.quantity -= quantity;
            System.out.println("Stock Removed");
        } else {
            System.out.println("Invalid Stock");
        }
    }

    int getStock() {
        return quantity;
    }

    public static void main(String[] args) {

        Product p = new Product();

        p.productName = "Laptop";
        p.price = 50000;

        p.addStock(10);
        p.removeStock(3);

        System.out.println("Product: " + p.productName);
        System.out.println("Price: " + p.price);
        System.out.println("Available Stock: " + p.getStock());
    }
}



