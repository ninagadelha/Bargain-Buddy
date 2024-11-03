package application.Posts;

import java.io.File;
import java.io.IOException;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import application.S3.*;

import application.Feed.FeedRepository;
import application.S3.Service;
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
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestParam;

@Controller      // this is needed for this to be an endpoint to springboot
@ServerEndpoint(value = "/post/")  // this is Websocket url
public class PostSocket {

	private final Service S3Service;

	//static variables
	private static PostRepository postRepo;

	private static FeedRepository feedRepo;

	private static UserRepository userRepo;

	private static
	/*
   * Grabs the MessageRepository singleton from the Spring Application
   * Context.  This works because of the @Controller annotation on this
   * class and because the variable is declared as static.
   * There are other ways to set this. However, this approach is
   * easiest.
	 */
	@Autowired
	public void setPostRepository(Service s3Service, PostRepository postRepository, FeedRepository feedRepository, UserRepository userRepository) {
		//setting static variables
		S3Service = s3Service;
		postRepo = postRepository;
		feedRepo = feedRepository;
		userRepo = userRepository;
	}

	// Store all socket session and their corresponding username.
	private static Map<Session, String> sessionUsernameMap = new Hashtable<>();
	private static Map<String, Session> usernameSessionMap = new Hashtable<>();

	private final Logger logger = LoggerFactory.getLogger(PostSocket.class);

	//onOpen sends the connecting user the feed queue
	@OnOpen
	public void onOpen(Session session, @PathParam("username") String username, @PathParam("password") String password)
      throws IOException {

		logger.info("Entered into Open");

    	// store connecting user information
		//stores in double direction who has connected
		sessionUsernameMap.put(session, username);
		usernameSessionMap.put(username, session);

		//Send chat history to the newly connected user
		sendPostQueueToParticularUser(username, getPostQueue(username));

		//don't need to alert other users in distinct way
	}


	@OnMessage
	public void onPost(Session session, String message) throws IOException {

		// Handle new messages
		logger.info("Entered into Message: Got Message:" + message);
		String username = sessionUsernameMap.get(session);

    // Direct message to a user using the format "@username <message>"
		if (message.startsWith("@")) {
			String destUsername = message.split(" ")[0].substring(1); 

      // send the message to the sender and receiver
			sendMessageToPArticularUser(destUsername, "[DM] " + username + ": " + message);
			sendMessageToPArticularUser(username, "[DM] " + username + ": " + message);

		}
		//CHANGE HERE
		else if (message.startsWith("search:")){
			String searchContent = message.split("search:")[1];

			// send the message to the sender and receiver
			String result = getAllMessagesWithString(searchContent);
			broadcast(result);
		}
    else { // broadcast
			broadcast(username + ": " + message);
		}

		// Saving chat history to repository
		msgRepo.save(new Message(username, message));
	}


	@OnClose
	public void onClose(Session session) throws IOException {
		logger.info("Entered into Close");

    // remove the user connection information
		String username = sessionUsernameMap.get(session);
		sessionUsernameMap.remove(session);
		usernameSessionMap.remove(username);

    // broadcase that the user disconnected
		String message = username + " disconnected";
		broadcast(message);
	}


	@OnError
	public void onError(Session session, Throwable throwable) {
		// Do error handling here
		logger.info("Entered into Error");
		throwable.printStackTrace();
	}


	private void sendMessageToPArticularUser(String username, String message) {
		try {
			usernameSessionMap.get(username).getBasicRemote().sendText(message);
		} 
    catch (IOException e) {
			logger.info("Exception: " + e.getMessage().toString());
			e.printStackTrace();
		}
	}


	private void broadcast(String message) {
		sessionUsernameMap.forEach((session, username) -> {
			try {
				session.getBasicRemote().sendText(message);
			} 
      catch (IOException e) {
				logger.info("Exception: " + e.getMessage().toString());
				e.printStackTrace();
			}

		});

	}

	//CHANGE HERE
	//Returns a message that contains the given string
	private String getAllMessagesWithString(String string){
		List<Message> messages = msgRepo.findAll();
		StringBuilder sb = new StringBuilder();
		if(messages != null && messages.size() != 0) {
			for (Message message : messages) {
				if (message.getContent().contains(string)) {
					sb.append(message.getContent() + "\n");
				}
			}
		}
		return sb.toString();
	}


  	// Gets the Chat history from the repositories
	private String getPostFeed(String username) {
		List<Post> feed = feedRepo.findPostByUserId(userRepo.findIdByName(username));
    
    // convert the list to a string
		StringBuilder sb = new StringBuilder();
		if(feed != null && feed.size() != 0) {
			for (Post post : feed) {
				PostDTO postData = getPostById(post.getId());

				sb.append(post. + ": " + post. + "\n");
			}
		}
		return sb.toString();
	}

}
