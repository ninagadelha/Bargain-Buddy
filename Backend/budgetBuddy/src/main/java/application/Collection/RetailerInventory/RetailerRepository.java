package application.Collection.RetailerInventory;

import application.Collection.Items.Item;
import application.Users.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface RetailerRepository extends JpaRepository<RetailerItem, Long> {

    RetailerItem findItemById(int id);

    List<RetailerItem> findAllByRetailerId(int id);

    RetailerItem findItemByItem(Item item);

    //Purpose of transactional?
    @Transactional
    void deleteItemById(int id);

    void deleteAllByRetailer(User user);
}
