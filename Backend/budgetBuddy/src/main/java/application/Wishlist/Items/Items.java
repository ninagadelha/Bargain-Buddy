package application.Wishlist.Items;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 *
 * @author Caleb and Nate
 */

@Entity
public class Items {

    /*
     * The annotation @ID marks the field below as the primary key for the table created by springboot
     * The @GeneratedValue generates a value if not already present, The strategy in this case is to start from 1 and increment for each table
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int userId = 0;
    private String item;
    private int price;
    private String category = "default";
    private String purchaseDate = "";
    private int purchasedBy = 0;

    public Items(String item, int price, int userId, String category) {
        this.userId = userId;
        this.item = item;
        this.price = price;
        this.category = category;
    }

    public Items(String item, int price, int userId, String category, String purchaseDate) {
        this.item = item;
        this.price = price;
        this.category = category;
        this.purchaseDate = purchaseDate;
        this.purchasedBy = userId;
    }

    public Items() {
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
