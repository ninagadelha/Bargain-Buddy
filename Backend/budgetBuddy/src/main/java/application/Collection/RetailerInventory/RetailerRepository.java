package application.Collection.RetailerInventory;

import application.Collection.Items.Item;
import application.Users.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface RetailerRepository extends JpaRepository<RetailerItem, Long> {

    RetailerItem findItemById(int id);

    List<RetailerItem> findAllByUserId(int id);

    //Purpose of transactional?
    @Transactional
    void deleteItemById(int id);

    @Transactional
    void deleteAllByUserId(int userId);
}
