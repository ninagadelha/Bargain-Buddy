package application.Posts;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import application.Posts.Feed.FeedPost;
import application.Posts.Feed.FeedRepository;
import application.S3.Service;
import application.Users.UserRepository;
import com.fasterxml.jackson.databind.util.JSONPObject;
import com.mysql.cj.xdevapi.JsonArray;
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
import org.springframework.stereotype.Controller;
import org.springframework.web.multipart.MultipartFile;

import static com.mysql.cj.xdevapi.Type.JSON;


//TODO: implement onLike and onComment

@Component    // this is needed for this to be an endpoint to springboot
@ServerEndpoint(value = "/post/")  // this is Websocket url
public class PostSocket {

    //static variables
    private static PostService postService;

    private static PostRepository postRepo;

    private static FeedRepository feedRepo;


    private static UserRepository userRepo;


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

//		String feed = getFeed(userRepo.findIdByName(username));
        //Give feed to user through socket method

        //don't need to alert other users in distinct way
    }


    @OnMessage
    public void onMessage(Session session, String message) throws IOException {

        // Handle new messages
        logger.info("Entered into post: Got Post");
        String username = sessionUsernameMap.get(session);

//		String action = jsonMessage.getString("action");
//
//		switch(action) {
//			case "create":
//				createPost(jsonMessage.getJSONObject("post"));
//				break;
//			case "update":
//				updatePost(jsonMessage.getJSONObject("post"));
//				break;
//			case "delete":
//				deletePost(jsonMessage.getInt("postId"));
//				break;
//			case "like":
//				onLike();
//			case "comment":
//				onComment();
//			default:
//				System.out.println("Unknown action: " + action);
//		}
    }
    //potentially check for header through the message

    //TODO: check if user post valid here
    //List<Friend> friendList = friendsRepo.findAllById(authorId);
    //Traverse through the friends list and add post to their feed
    int post = -1;
//		try{
//			post = postService.createPost(file, caption, authorId, retailerId);
//		}
//		catch(Exception e){
//			logger.info(e.toString());
//		}
//		if (post != -1){
//			for (Friend friend : friendList) {
//				if (friend.isActive()){
//					sendMessageToPArticularUser(friend.getUsername(), post);
//				}
//				else {
//					FeedPost feedPost = new FeedPost(postRepo.findById(post), friend.getId());
//					feedRepo.save(feedPost);
//				}
//			}
//		}
//		else{
//			logger.info("Failed to post.");
//		}
//		broadcast("postId: "+ post);

    //Post is saved to db by service class
}


//	@OnClose
//	public void onClose(Session session) throws IOException {
//		logger.info("Entered into Close");
//
//    // remove the user connection information
//		String username = sessionUsernameMap.get(session);
//		sessionUsernameMap.remove(session);
//		usernameSessionMap.remove(username);
//		//no need for close to do anything besides killing connection.
//	}
//
//
//	@OnError
//	public void onError(Session session, Throwable throwable) {
//		// Do error handling here
//		logger.info("Entered into Error");
//		throwable.printStackTrace();
//	}
//
//
//	private void sendPostToParticularUser(String username, int postId) {
//		try {
//			PostDTO dto = postService.getPostById(postId);
//			usernameSessionMap.get(username).getBasicRemote().sendText(dto.toString());
//		}
//    	catch (IOException e) {
//			logger.info("Exception: " + e.getMessage().toString());
//			e.printStackTrace();
//		}
//}


//	private void broadcast(String message) {
//		sessionUsernameMap.forEach((session, username) -> {
//			try {
//				session.getBasicRemote().sendText(message);
//			}
//      	catch (IOException e) {
//				logger.info("Exception: " + e.getMessage().toString());
//				e.printStackTrace();
//			}
//
//		});
//
//	}
//
//
//	//returns a users feed while removing said feed posts from the feed repository
//	private String getFeed(int userId){
//		List<Post> feed = feedRepo.findAllPostsByUserId(userId);
//		//May need to change this to string implementation
//		List<PostDTO> postList = new ArrayList<>();
//		// convert the feed to a string
//		if(feed != null && !feed.isEmpty()) {
//			for (Post post : feed) {
//				PostDTO postData = postService.getPostById(post.getId());
//				postList.add(postData);
//				feedRepo.deleteByPostId(post.getId());
//			}
//		}
//		return postList.toString();
//	}
//
//
//	//TODO: implement onLike and onComment
//	private String onLike(){
//
//	}
//
//	private String onComment(){
//
//	}


