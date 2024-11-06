package application.Wishlist.Items;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 *
 * @author Caleb and Nate
 *
 */

public interface ItemsRepository extends JpaRepository<Items, Long> {
    List<Items> findByUserId(int userId);

    List<Items> findPurchasedByUserId(int purchasedBy);

    List<Items> findByCategory(String category);

    Items findById(int id);

    @Transactional
    void deleteById(int userId);
}

