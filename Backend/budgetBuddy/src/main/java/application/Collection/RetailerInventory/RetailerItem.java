package application.Collection.RetailerInventory;
import application.Collection.Items.Item;
import jakarta.persistence.*;

@Entity
public class RetailerItem extends Item{

    private int stock;

    public int getStock() {
        return stock;
    }
    public void setStock(int count) {
        this.stock = count;
    }


}
