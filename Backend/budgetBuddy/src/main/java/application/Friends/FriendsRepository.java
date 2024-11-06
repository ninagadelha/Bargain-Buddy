package application.Friends;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 *
 * @author Caleb and Nate
 *
 */

public interface FriendsRepository extends JpaRepository<Friends, Long> {
    Friends findById(int id);

    List<Friends> findByUserId(int userId);

    @Transactional
    void deleteById(int id);
}

