package application.Wishlist.Wishlists;

import application.Wishlist.Items.Items;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 *
 * @author Caleb and Nate
 *
 */

public interface WishlistRepository extends JpaRepository<Wishlist, Long> {
    List<Wishlist> findByUserId(int userId);

    Wishlist findById(int id);

    @Transactional
    void deleteById(int id);
}
