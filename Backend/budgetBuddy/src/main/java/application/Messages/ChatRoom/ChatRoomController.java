package application.Messages.ChatRoom;

import java.util.List;

import application.Friends.FriendsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

//import application.Messages.Message.Message;
//import application.Messages.Message.MessageRepository;

/**
 *
 * @author Caleb and Nate
 *
 */

@RestController
public class ChatRoomController {
    @Autowired
    ChatRoomRepository chatRoomRepository;

//    @Autowired
//    MessageRepository messageRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @GetMapping(path = "/friends")
    List<ChatRoom> getAllChatRooms(){
        return chatRoomRepository.findAll();
    }

    @GetMapping(path = "/friends/{id}")
    ChatRoom getChatRoomById( @PathVariable int id){
        return chatRoomRepository.findById(id);
    }

    @PostMapping(path = "/friends")
    String createChatRoom(@RequestBody ChatRoom chatRoom){
        if (chatRoom == null)
            return failure;
        chatRoomRepository.save(chatRoom);
        return success;
    }

//    @PutMapping("/chats/{id}")
//    ChatRoom updateUser(@PathVariable int id, @RequestBody ChatRoom request){
//        ChatRoom user = chatRoomRepository.findById(id);
//        if(user == null)
//            return null;
//        chatRoomRepository.save(request);
//        return chatRoomRepository.findById(id);
//    }

//    @PutMapping("/chats/{chatId}/messages/{messageId}")
//    String assignMessageToChatRoom(@PathVariable int chatId,@PathVariable int messageId){
//        ChatRoom chatRoom = chatRoomRepository.findById(chatId);
//        Message message = messageRepository.findById(messageId);
//        if(chatRoom == null || message == null)
//            return failure;
//        laptop.setUser(user);
//        message.setUserId(chatRoom.getSender().getId());
//        user.setLaptop(laptop);
//        chatRoom.setMessages();
//        userRepository.save(user);
//        return success;
//    }

    @DeleteMapping(path = "/friends/{id}")
    String deleteChatRoom(@PathVariable int id){
        chatRoomRepository.deleteById(id);
        return success;
    }
}
