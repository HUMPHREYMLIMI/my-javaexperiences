class Product {
    private int id;
    private double price;
    private int quantity;

    // TODO: constructor
    public Product(int id, double price, int quantity) {
        this.id = id;
        this.price=price;
       this.quantity= quantity;
    }

    // TODO: getter and setter for price (price > 0)
    public double getPrice() { return price; }
    public void setPrice(double newPrice) {
        if (newPrice > 0) {
           this.price = newPrice;
        } else {
            System.out.println("Price must be positive!");
        }
    }

    // TODO: getter and setter for quantity (quantity >= 0)
    public int  getQuantity() { return quantity; }
    public void setQuantity(int newQty) {
        if (newQty >= 0) {
            this.quantity = newQty;
        } else {
            System.out.println("Quantity cannot be negative!");
        }
    }
}
