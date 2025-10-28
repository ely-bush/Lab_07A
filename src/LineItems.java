public class LineItems{
    Product product;
    int quantity;
    public LineItems(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }
    public int getQuantity(){
        return quantity;
    }
    public double getPrice(){
        return product.getPrice();
    }
    public String getName(){
        return product.getName();
    }
    public double getLineTotal() {
        return product.getPrice() * quantity;
    }
    public String toString(){
        return product.toString() + " quantity: " + quantity;
    }
}