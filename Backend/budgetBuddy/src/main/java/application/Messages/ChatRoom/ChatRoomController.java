package application.Messages.ChatRoom;

import java.util.List;

import application.Collection.List.WishList.Wishlist;
import application.Messages.Message.Message;
import application.Messages.Message.MessageRepository;
import application.Users.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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

    @Operation(summary = "Get all chatrooms",
            description = "Fetches all chatrooms")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved chatrooms",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ChatRoom.class))),
    })
    @GetMapping(path = "/chats")
    List<ChatRoom> getAllChatRooms(){
        return chatRoomRepository.findAll();
    }

    @Operation(summary = "Gets a specific chatroom from database",
            description = "Fetches chatroom associated with a given user ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved chatroom",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ChatRoom.class))),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Chatroom not found for the ID",
                    content = @Content)
    })
    @GetMapping(path = "/chats/{id}")
    ChatRoom getChatRoomById( @PathVariable int id){
        return chatRoomRepository.findById(id);
    }

    @Operation(summary = "Get all chatrooms for a user",
            description = "Fetches all chatrooms associated with a given user ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved chatrooms",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ChatRoom.class))),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Chatrooms not found for the user",
                    content = @Content)
    })
    @GetMapping(path = "/chat")
    List<ChatRoom> getChatRooms(@RequestParam User user){
        return chatRoomRepository.findChatRoomBySender(user);
    }

    @Operation(summary = "Get all groupchats",
            description = "Fetches all groupchats")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved groupchats",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ChatRoom.class))),
    })
    @GetMapping(path = "/groupChats")
    List<ChatRoom> getAllGroupChatRooms(){
        return chatRoomRepository.findByIsGroupChat(true);
    }

    @Operation(summary = "Add message to chatroom",
            description = "Adds message to a chatroom for everyone associated with it")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully added message",
                    content = @Content),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Chatroom not found for the chatroom id",
                    content = @Content)
    })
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

    @Operation(summary = "Add chatroom to user",
            description = "Adds chatroom to a user and the recipient")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully added chatroom",
                    content = @Content),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content)
    })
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

    @Operation(summary = "Add groupchat",
            description = "Adds a groupchat to the database so there will be a unique id to use for the websocket" +
                    "that everyone can use to chat with a group")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully added groupchat",
                    content = @Content),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content)
    })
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

    @Operation(summary = "Deletes a chatroom",
            description = "Deletes a chatroom")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully deleted chatroom",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Chatroom not found for the ID",
                    content = @Content)
    })
    @DeleteMapping(path = "/chats/{id}")
    String deleteChatRoom(@PathVariable int id){
        chatRoomRepository.deleteById(id);
        return success;
    }
}
