package application.Posts;
6
import java.io.IOException;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import application.Posts.Feed.FeedRepository;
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
import org.springframework.web.multipart.MultipartFile;



//TODO: implement onLike and onComment



@Controller      // this is needed for this to be an endpoint to springboot
@ServerEndpoint(value = "/post/")  // this is Websocket url
public class PostSocket {

	//static variables
	private static PostService postService;

	private static PostRepository postRepo;

	private static FeedRepository feedRepo;

	private static UserRepository userRepo;
	private final Service service;

	public PostSocket(Service service) {
		this.service = service;
	}

	private static
	/*
   * Grabs the MessageRepository singleton from the Spring Application
   * Context.  This works because of the @Controller annotation on this
   * class and because the variable is declared as static.
   * There are other ways to set this. However, this approach is
   * easiest.
	 */
	@Autowired
	public void initializeSocket(PostService service, PostRepository postRepository, FeedRepository feedRepository, UserRepository userRepository) {
		//setting static variables
		postService = service;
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

		String feed = getPostFeed();
		Session.

		//don't need to alert other users in distinct way
	}


	@OnMessage
	public void onPost(Session session, MultipartFile file, String caption, int authorId, int retailerId) throws IOException {

		// Handle new messages
		logger.info("Entered into post: Got Post");
		String username = sessionUsernameMap.get(session);

    	//TODO: check if user post valid here

		int post = -1;
		try{
			postService.createPost(file, caption, authorId, retailerId);
		}
		catch(Exception e){
			logger.info(e.toString());
		}
		broadcast("postId: "+ post);

		//Post is saved to db by service class
	}


	@OnClose
	public void onClose(Session session) throws IOException {
		logger.info("Entered into Close");

    // remove the user connection information
		String username = sessionUsernameMap.get(session);
		sessionUsernameMap.remove(session);
		usernameSessionMap.remove(username);

    // broadcast that the user disconnected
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

//	//CHANGE HERE
//	//Returns a message that contains the given string
//	private String getAllMessagesWithString(String string){
//		List<Message> messages = msgRepo.findAll();
//		StringBuilder sb = new StringBuilder();
//		if(messages != null && messages.size() != 0) {
//			for (Message message : messages) {
//				if (message.getContent().contains(string)) {
//					sb.append(message.getContent() + "\n");
//				}
//			}
//		}
//		return sb.toString();
//	}


	//TODO: implement onLike and onComment
//	private onLike(){
//
//	}
//
//	private onComment(){
//
//	}

}
