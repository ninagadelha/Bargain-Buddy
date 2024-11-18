package application.Collection.List.WishList;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 *
 * @author Caleb and Nate
 */

@Entity
public class Wishlist {

    /*
     * The annotation @ID marks the field below as the primary key for the table created by springboot
     * The @GeneratedValue generates a value if not already present, The strategy in this case is to start from 1 and increment for each table
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int userId;
    private String listName;
    private int total;

    public Wishlist(String listName, int userId) {
        this.userId = userId;
        this.listName = listName;
        this.total = 0;
    }

    public Wishlist() {
    }

    public int getId() {return this.id;}

    public void setId(int id) {this.id = id;}

    public int getUserId() {return this.userId;}

    public void setUserId(int userId) {this.userId = userId;}

    public String getListName() {return this.listName;}

    public void setListName(String listName) {this.listName = listName;}

    public int getTotal() {return this.total;}

    public void setTotal(int total) {this.total = total;}

}
