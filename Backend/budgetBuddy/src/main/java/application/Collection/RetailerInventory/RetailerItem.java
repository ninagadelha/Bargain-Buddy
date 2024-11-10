package application.Collection.RetailerInventory;
import application.Collection.Items.Item;
import jakarta.persistence.*;

@Entity
public class RetailerItem{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //perhaps eventually change this to User type
    private int id;

    private int userId = 0;

    private int stock;

    private String item;

    private int price;

    private String category = "default";

    public RetailerItem(String item, int price, int userId, String category) {
        this.userId = userId;
        this.item = item;
        this.price = price;
        this.category = category;
    }

    public RetailerItem() {
    }

    public int getId() {
        return id;
    }
    public int getStock() {
        return stock;
    }
    public void setStock(int count) {
        this.stock = count;
    }

<<<<<<< Updated upstream

=======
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
>>>>>>> Stashed changes
}
