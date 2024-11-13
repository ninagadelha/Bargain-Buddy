package application.Collection.Items;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 *
 * @author Caleb and Nate
 */

//Not a super heavy need to have an items controller or Repo: see one of two viable methods for dealing with items
//(1) have item have more fields: for user type, list type, etc. this complicates quickly and is a tad harder to
//understand and use quickly-
//(2) have separate controllers and classes for different types of lists, and keep items agnostic of anything
//not related to themselves like user. have an interface/parent class for list controllers.

    //Item is not per say a directly accessible class, it cannot be created in general form by user, but instead describes the
    //object that many different types of lists use.
@Entity
public class Item {

    /*
     * The annotation @ID marks the field below as the primary key for the table created by springboot
     * The @GeneratedValue generates a value if not already present, The strategy in this case is to start from 1 and increment for each table
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //perhaps eventually change this to User type
    private int id;
    private int userId = 0;
    private String item;
    private int price;
    //If we are going to have seperate controllers and tables for specific lists then category isn't necessary
    private String category = "default";
    private String purchaseDate = "";
    private int purchasedBy = 0;

    public Item(String item, int price, int userId, String category) {
        this.userId = userId;
        this.item = item;
        this.price = price;
        this.category = category;
    }

    public Item(String item, int price, int userId, String category, String purchaseDate) {
        this.item = item;
        this.price = price;
        this.category = category;
        this.purchaseDate = purchaseDate;
        this.purchasedBy = userId;
    }

    public Item() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPrice() { return this.price; }

    public void setPrice(int price) { this.price = price; }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public int getUserId() { return userId; }

    public void setUserId(int userId) { this.userId = userId; }

    public String getCategory() { return category; }

    public void setCategory(String category) { this.category = category; }

    public String getPurchaseDate() { return purchaseDate; }

    public void setPurchaseDate(String purchaseDate) { this.purchaseDate = purchaseDate; }

    public int getPurchasedBy() { return purchasedBy; }

    public void setPurchasedBy(int purchasedBy) { this.purchasedBy = purchasedBy; }
}

