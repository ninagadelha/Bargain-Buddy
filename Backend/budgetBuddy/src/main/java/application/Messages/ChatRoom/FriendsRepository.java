package application.Messages.ChatRoom;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Caleb and Nate
 *
 */

public interface FriendsRepository extends JpaRepository<ChatRoom, Long> {
    ChatRoom findById(int id);

    @Transactional
    void deleteById(int id);
}
