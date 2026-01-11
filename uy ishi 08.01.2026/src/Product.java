public class Product {
    private String price;
    private String quantity;

    public Product(String price, String quantity) {
        this.price = price;
        this.quantity = quantity;
    }

    public Product() {
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getPrice() {
        return price;
    }

    public String getQuantity() {
        return quantity;
    }
}
