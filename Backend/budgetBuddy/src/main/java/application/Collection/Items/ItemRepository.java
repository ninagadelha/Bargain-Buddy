package application.Collection.Items;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 *
 * @author Caleb and Nate
 *
 */

public interface ItemRepository extends JpaRepository<Item, Long> {

    //remove after rework
    List<Item> findByUserId(int userId);

    //Remove after rework
    List<Item> findPurchasedByUserId(int purchasedBy);

    List<Item> findByCategory(String category);

    Item findById(int id);

    @Transactional
    void deleteById(int userId);
}

