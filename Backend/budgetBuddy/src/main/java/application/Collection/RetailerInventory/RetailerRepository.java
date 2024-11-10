package application.Collection.RetailerInventory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface RetailerRepository extends JpaRepository<RetailerItem, Long> {

    RetailerItem findItemById(int id);

    List<RetailerItem> findAllByUserId(int id);

    List<RetailerItem> findByUserId(int userId);

    List<RetailerItem> findByCategory(String category);

//    @Transactional
//    void deleteByUserId(int userId);

    @Transactional
    void deleteItemById(int id);

    @Transactional
    void deleteAllByUserId(int userId);
}
