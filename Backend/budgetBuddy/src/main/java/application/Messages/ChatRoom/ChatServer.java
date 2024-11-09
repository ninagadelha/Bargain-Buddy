package application.Messages.ChatRoom;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Map;

import application.Messages.Message.Message;
import application.Messages.Message.MessageRepository;
import application.Users.User;
import application.Users.UserRepository;
import jakarta.websocket.OnClose;
import jakarta.websocket.OnError;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Represents a WebSocket chat server for handling real-time communication
 * between users. Each user connects to the server using their unique
 * username.
 *
 * This class is annotated with Spring's `@ServerEndpoint` and `@Component`
 * annotations, making it a WebSocket endpoint that can handle WebSocket
 * connections at the "/chat/{username}" endpoint.
 *
 * Example URL: ws://localhost:8080/chat/username
 *
 * The server provides functionality for broadcasting messages to all connected
 * users and sending messages to specific users.
 */
@ServerEndpoint("/chatRoom/{chatId}")
@Component
public class ChatServer {

    // Store all socket session and their corresponding username
    // Two maps for the ease of retrieval by key
//    private static Map<Integer, Map<Session, String>> sessionGetsUsername = new Hashtable<>();
//    private static Map<Integer, Map<String, Session>> usernameGetsSession = new Hashtable<>();
    private static Map<Session, Integer> sessionGetsChatId = new Hashtable<>();
    private static Map<Integer, Session> chatIdGetsSession = new Hashtable<>();

    private static MessageRepository messageRepository;
    private static ChatRoomRepository chatRoomRepository;
//    private static Map < Session, String > sessionUsernameMap = new Hashtable < > ();
//    private static Map < String, Session > usernameSessionMap = new Hashtable < > ();

    // server side logger
    private final Logger logger = LoggerFactory.getLogger(ChatServer.class);



//    private Integer serverId;
//    private ChatRoom chatRoom;

    @Autowired
    public void setMessageRepository(MessageRepository repo) {
        messageRepository = repo;
    }

    @Autowired
    public void setChatRoomRepository(ChatRoomRepository repo) {
        chatRoomRepository = repo;
    }

    /**
     * This method is called when a new WebSocket connection is established.
     *
     * @param session represents the WebSocket session for the connected user.
     * @param chatId username specified in path parameter.
     */
    @OnOpen
    public void onOpen(Session session, @PathParam("chatId") int chatId) throws IOException {

        ChatRoom chatRoom = chatRoomRepository.findById(chatId);
        User user = chatRoom.getSender();
        String userName = user.getName();

        // server side log
        logger.info("[onOpen] " + userName);

        chatIdGetsSession.put(chatId, session);
        sessionGetsChatId.put(session, chatId);

        broadcast(chatId, "* " + userName + " is active");
        Integer other = chatRoom.getAssociatedId();
        if(chatIdGetsSession.get(other) != null) {
            broadcast(other, "* " + userName + " is active");
        }
    }

    /**
     * Handles incoming WebSocket messages from a client.
     *
     * @param session The WebSocket session representing the client's connection.
     * @param message The message received from the client.
     */
    @OnMessage
    public void onMessage(Session session, String message) throws IOException {

//        ChatRoom chatRoom = sessionGetsChatRoom.get(session);
        Integer chatId = sessionGetsChatId.get(session);
        ChatRoom chatRoom = chatRoomRepository.findById(chatId);
        String userName = chatRoom.getSender().getName();
//        String username = sessionGetsUsername.get(serverId).get(session);

        broadcast(chatId,  userName + ": " + message);
        Integer other = chatRoom.getAssociatedId();
        if(chatIdGetsSession.get(other) != null) {
            broadcast(other, userName + ": " + message);
        }

        // server side log
        logger.info("[onMessage] " + userName + ": " + message);

//        Message message1 = new Message(chatRoom.getSender().getId(), chatRoom.getRecipient().getId(), message, "today", "now");
//        Message message2 = message1.flipSenderReceiver(message1);
//        chatRoom.addMessage(message1);
//        messageRepository.save(message1);
//        chatRoomRepository.save(chatRoom);
//        chatRoom.setChatId(chatRoom.getAssociatedId());
//        chatRoom.addMessage(message2);
//        messageRepository.save(message2);
//        chatRoomRepository.save(chatRoom);
//        chatRoom.setChatId(chatRoom.getAssociatedId());
    }

    /**
     * Handles the closure of a WebSocket connection.
     *
     * @param session The WebSocket session that is being closed.
     */
    @OnClose
    public void onClose(Session session) throws IOException {

        Integer chatId = sessionGetsChatId.get(session);
        ChatRoom chatRoom = chatRoomRepository.findById(chatId);
        String username = chatRoom.getSender().getName();
        // server side log
        logger.info("[onClose] " + username);

        sessionGetsChatId.remove(session);
        chatIdGetsSession.remove(chatRoom.getChatId());

        // send the message to chat
//        broadcast(chatId, username + " left the chat");
        Integer other = chatRoom.getAssociatedId();
        if(chatIdGetsSession.get(other) != null) {
            broadcast(other, "* " + username + " left the chat");
        }
    }

    /**
     * Handles WebSocket errors that occur during the connection.
     *
     * @param session   The WebSocket session where the error occurred.
     * @param throwable The Throwable representing the error condition.
     */
    @OnError
    public void onError(Session session, Throwable throwable) {

        Integer chatId = sessionGetsChatId.get(session);
        ChatRoom chatRoom = chatRoomRepository.findById(chatId);
        // get the username from session-username mapping
        String username = chatRoom.getSender().getName();

        logger.info("[onError] " + username + ": " + throwable.getMessage());
    }
    private void broadcast(Integer chatId, String message) {
        try {
            chatIdGetsSession.get(chatId).getBasicRemote().sendText(message);
        } catch (IOException e) {
            logger.info("[DM Exception] " + e.getMessage());
        }
    }
}