package application.Collection.RetailerInventory;
import application.Collection.Items.Item;
import application.Users.User;
import jakarta.persistence.*;

@Entity
public class RetailerItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "retailer_id")
    private User retailer;

    @OneToOne
    @JoinColumn(name = "item_id")
    private Item item;

    private int count;


    public RetailerItem() {

    }
    public RetailerItem(Item item, int count) {
        this.item = item;
        this.count = count;
    }

    public Item getItem() {
        return item;
    }
    public void setItem(Item item) {
        this.item = item;
    }
    public int getCount() {
        return count;
    }
    public void setCount(int count) {
        this.count = count;
    }


}
