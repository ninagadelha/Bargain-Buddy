package coms309.RetailerOperations;


import java.util.Objects;

/**
 * Provides the Definition/Structure for a product.
 *
 * @author Nate Couture
 */

public class Product {

    //no id for now

    private String product;

    private float price;

    private float netWeight;

    private String brand;

    public Product(int id, String product, float price, float netWeight, String brand) {
        this.product = product;
        this.price = price;
        this.netWeight = netWeight;
        this.brand = brand;
    }

//    public void setId(int id) {
//        this.id = id;
//    }
//
//    public int getId() {
//        return this.id;
//    }

    public String getProduct() {
        return this.product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public float getPrice() {
        return this.price;
    }

    //Sets the price of a product
    public void setPrice(float price) {
        this.price = price;
    }

    public float getNetWeight() {
        return this.netWeight;
    }

    public void setNetWeight(float netWeight) {
        this.netWeight = netWeight;
    }

    public String getBrand() {
        return this.brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    @Override
    public String toString() {
        return brand + " "
                + product + " costs "
                + price + " and weighs "
                + netWeight;
    }

    @Override
    public boolean equals(Object obj) {
        //check class
        if (this == obj) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        Product product = (Product) obj;
        return Objects.equals(brand, product.brand) && Objects.equals(this.product, product.product);
    }

    //Ensures same product are hashed to same bucket
    @Override
    public int hashCode() {
        return Objects.hash(this.brand, this.product);
    }

}
