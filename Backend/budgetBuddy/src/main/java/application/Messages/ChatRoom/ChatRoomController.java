package application.Messages.ChatRoom;

import java.util.List;

import application.Messages.Message.Message;
import application.Messages.Message.MessageRepository;
import application.Users.User;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";
    private MessageRepository messageRepository;

    @GetMapping(path = "/chats")
    List<ChatRoom> getAllChatRooms(){
        return chatRoomRepository.findAll();
    }

    @GetMapping(path = "/chats/{id}")
    ChatRoom getChatRoomById( @PathVariable int id){
        return chatRoomRepository.findById(id);
    }

    @GetMapping(path = "/chat")
    List<ChatRoom> getChatRooms(@RequestParam User user){
        return chatRoomRepository.findChatRoomBySender(user);
    }

    @GetMapping(path = "/groupChats")
    List<ChatRoom> getAllGroupChatRooms(){
        return chatRoomRepository.findByIsGroupChat(true);
    }

    @PostMapping(path = "/saveMessage/{chatRoomId}")
    String createMessage(@RequestBody Message message, @PathVariable int chatRoomId){
        ChatRoom chatRoom = chatRoomRepository.findById(chatRoomId);
        List<ChatRoom> chatRooms = chatRoomRepository.findChatRoomBySender(chatRoom.getRecipient());
        ChatRoom otherPerson = null;
        for(ChatRoom room : chatRooms){
            if(room.getRecipient().equals(chatRoom.getSender())){
                otherPerson = chatRoomRepository.findById(room.getChatId());
            }
        }
        if(otherPerson == null){
            return failure;
        }
        chatRoom.addMessage(message);
        otherPerson.addMessage(message.flipSenderReceiver(message));
        chatRoomRepository.save(chatRoom);
        chatRoomRepository.save(otherPerson);
        messageRepository.save(message);
        messageRepository.save(message.flipSenderReceiver(message));
        return success;
    }

    @PostMapping(path = "/chats")
    String createChatRoom(@RequestParam("sender") User sender, @RequestParam("recipient") User recipient){
        if (sender == null || recipient == null)
            return failure;
        ChatRoom chatRoom = new ChatRoom(sender, recipient);
        ChatRoom otherPerson = new ChatRoom(chatRoom.getRecipient(), chatRoom.getSender());
        chatRoomRepository.save(chatRoom);
        chatRoomRepository.save(otherPerson);
        chatRoom.setServerId(chatRoom.getChatId());
        otherPerson.setServerId(chatRoom.getServerId());
        chatRoom.setAssociatedId(otherPerson.getChatId());
        otherPerson.setAssociatedId(chatRoom.getChatId());
        chatRoomRepository.save(chatRoom);
        chatRoomRepository.save(otherPerson);
        return success;
    }

    @PostMapping(path = "/groupChat")
    String createChatRoom(@RequestParam("groupName") String name){
        ChatRoom chatRoom = new ChatRoom(name);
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

    @DeleteMapping(path = "/chats/{id}")
    String deleteChatRoom(@PathVariable int id){
        chatRoomRepository.deleteById(id);
        return success;
    }
}
