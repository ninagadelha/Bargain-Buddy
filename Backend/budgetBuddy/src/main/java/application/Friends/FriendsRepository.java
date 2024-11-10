package application.Friends;

import application.Users.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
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

    @Query("SELECT friend.friend FROM Friends friend WHERE friend.user.id = :userId" )
    List<User> findAllByUserId(int userId);

    @Transactional
    void deleteById(int id);
}

