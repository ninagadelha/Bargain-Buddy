package application.Messages.ChatRoom;

import application.Users.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 *
 * @author Caleb and Nate
 *
 */

public interface ChatRoomRepository extends JpaRepository<ChatRoom, Long> {
    ChatRoom findById(int id);

    List<ChatRoom> findByIsGroupChat(Boolean isGroupChat);

    List<ChatRoom> findChatRoomBySender(User user);

    @Transactional
    void deleteById(int id);
}
