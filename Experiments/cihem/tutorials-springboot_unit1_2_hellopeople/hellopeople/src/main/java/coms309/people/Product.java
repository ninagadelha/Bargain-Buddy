package coms309.people;


/**
 * Provides the Definition/Structure for the product row
 *
 * @author Caleb Hemmestad
 */

public class Product {

    private String product;

    private double price;

    private String store;

    public Product(){

    }

    public Product(String product, double price, String store){
        this.product = product;
        this.price = price;
        this.store = store;
    }

    public String getProduct() {
        return this.product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public Double getPrice() {
        return this.price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getStore() {
        return this.store;
    }

    public void setStore(String store) {
        this.store = store;
    }

    @Override
    public String toString() {
        return "Product: " + product + ", Price: "
               + price + ", Store: "
               + store;
    }
}
