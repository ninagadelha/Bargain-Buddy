//package application.Messages.ChatRoom;
//
//import java.util.List;
//
//import application.Messages.Message.Message;
//import application.Messages.Message.MessageRepository;
//import application.Users.User;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
////import application.Messages.Message.Message;
////import application.Messages.Message.MessageRepository;
//
///**
// *
// * @author Caleb and Nate
// *
// */
//
//@RestController
//public class ChatRoomController {
//
//    @Autowired
//    ChatRoomRepository chatRoomRepository;
//
//    private String success = "{\"message\":\"success\"}";
//    private String failure = "{\"message\":\"failure\"}";
//    private MessageRepository messageRepository;
//
//    @GetMapping(path = "/chats")
//    List<ChatRoom> getAllChatRooms(){
//        return chatRoomRepository.findAll();
//    }
//
//    @GetMapping(path = "/chats/{id}")
//    ChatRoom getChatRoomById( @PathVariable int id){
//        return chatRoomRepository.findById(id);
//    }
//
//    @GetMapping(path = "/chat")
//    List<ChatRoom> getChatRooms(@RequestParam User sender){
//        return chatRoomRepository.findChatRoomByUser(sender);
//    }
//
//    @PostMapping(path = "/saveMessage/{chatRoomId}")
//    String createMessage(@RequestBody Message message, @PathVariable int chatRoomId){
//        ChatRoom chatRoom = chatRoomRepository.findById(chatRoomId);
//        List<ChatRoom> chatRooms = chatRoomRepository.findChatRoomByUser(chatRoom.getRecipient());
//        ChatRoom otherPerson = null;
//        for(ChatRoom room : chatRooms){
//            if(room.getRecipient().equals(chatRoom.getSender())){
//                otherPerson = chatRoomRepository.findById(room.getChatId());
//            }
//        }
//        if(otherPerson == null){
//            return failure;
//        }
//        chatRoom.addMessage(message);
//        otherPerson.addMessage(message.flipSenderReceiver(message));
//        chatRoomRepository.save(chatRoom);
//        chatRoomRepository.save(otherPerson);
//        messageRepository.save(message);
//        messageRepository.save(message.flipSenderReceiver(message));
//        return success;
//    }
//
//    @PostMapping(path = "/chats")
//    String createChatRoom(@RequestBody ChatRoom chatRoom){
//        if (chatRoom == null)
//            return failure;
//        ChatRoom otherPerson = new ChatRoom(chatRoom.getRecipient(), chatRoom.getSender());
//        otherPerson.setServerId(chatRoom.getServerId());
//        chatRoom.setAssociatedId(otherPerson.getChatId());
//        otherPerson.setAssociatedId(chatRoom.getChatId());
//        chatRoomRepository.save(chatRoom);
//        chatRoomRepository.save(otherPerson);
//        return success;
//    }
//
////    @PutMapping("/chats/{id}")
////    ChatRoom updateUser(@PathVariable int id, @RequestBody ChatRoom request){
////        ChatRoom user = chatRoomRepository.findById(id);
////        if(user == null)
////            return null;
////        chatRoomRepository.save(request);
////        return chatRoomRepository.findById(id);
////    }
//
////    @PutMapping("/chats/{chatId}/messages/{messageId}")
////    String assignMessageToChatRoom(@PathVariable int chatId,@PathVariable int messageId){
////        ChatRoom chatRoom = chatRoomRepository.findById(chatId);
////        Message message = messageRepository.findById(messageId);
////        if(chatRoom == null || message == null)
////            return failure;
////        laptop.setUser(user);
////        message.setUserId(chatRoom.getSender().getId());
////        user.setLaptop(laptop);
////        chatRoom.setMessages();
////        userRepository.save(user);
////        return success;
////    }
//
//    @DeleteMapping(path = "/chats/{id}")
//    String deleteChatRoom(@PathVariable int id){
//        chatRoomRepository.deleteById(id);
//        return success;
//    }
//}
