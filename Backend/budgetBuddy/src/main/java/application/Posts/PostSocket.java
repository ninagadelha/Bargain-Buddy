package application.Posts;

import java.io.IOException;

import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import application.Friends.FriendsRepository;
import application.Posts.Engagements.Comment;
import application.Posts.Engagements.CommentRepository;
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
import org.json.JSONObject;



@Component    // this is needed for this to be an endpoint to springboot
@ServerEndpoint(value = "/post/{username}")  // this is Websocket url
public class PostSocket {


    //static variables

    private static PostRepository postRepo;

    private static FriendsRepository friendRepo;

    private static UserRepository userRepo;

    private static CommentRepository commentRepo;

    /*
     * Grabs the MessageRepository singleton from the Spring Application
     * Context.  This works because of the @Controller annotation on this
     * class and because the variable is declared as static.
     * There are other ways to set this. However, this approach is
     * easiest.
     */
    @Autowired
    public void initializeSocket(PostRepository postRepository, UserRepository userRepository, FriendsRepository friendRepository, CommentRepository commentRepository) {
        //setting static variables
        postRepo = postRepository;
        userRepo = userRepository;
        friendRepo = friendRepository;
        commentRepo = commentRepository;
    }

    // Store all socket session and their corresponding username.
    private static Map<Session, String> sessionUsernameMap = new Hashtable<>();
    private static Map<String, Session> usernameSessionMap = new Hashtable<>();

    private final Logger logger = LoggerFactory.getLogger(PostSocket.class);

    //onOpen sends the connecting user the feed queue
    @OnOpen
    public void onOpen(Session session, @PathParam("username") String username)
            throws IOException {

        logger.info("Entered into Open");
        logger.info(username);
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
        logger.info("Entered into post: Got Post");
        String username = sessionUsernameMap.get(session);

        JSONObject jsonObj = new JSONObject(message);
        String action = jsonObj.getString("action");
        int postId = jsonObj.getInt("postId");
        int userId = jsonObj.getInt("userId");

        switch (action) {
            case "like":
                onLike(userId, postId);
                break;
            case "comment":
                String comment = jsonObj.getString("comment");
                onComment(userId, postId, comment);
                break;
            default:
                System.out.println("Unknown action: " + action);
        }
    }


	@OnClose
	public void onClose(Session session) throws IOException {
		logger.info("Entered into Close");

    // remove the user connection information
		String username = sessionUsernameMap.get(session);
		sessionUsernameMap.remove(session);
		usernameSessionMap.remove(username);
		//no need for close to do anything besides killing connection.
	}


	@OnError
	public void onError(Session session, Throwable throwable) {
		// Do error handling here
		logger.info("Entered into Error");
		throwable.printStackTrace();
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

	//TODO: implement onLike and onComment
	private void onLike(int userId, int postId){
        /**When a user likes a post, we should send an alert to the poster that <username> has
         * liked their post. We should also send it to all friends who have
         * the post in their feed (we say that a post is in a user's feed when they are a friend and have a socket open)
         * Find author of post (authorId) -> alert them of like -> find friends of author -> check if they have socket open ->
         * broadcast to them if open or message them a like on certain post
         */

        Post post = postRepo.findById(postId);
        post.setLikes(post.getLikes() + 1);
        postRepo.save(post);
        User poster = postRepo.findAuthorByPostId(postId);
        String usernameOfPoster = poster.getName();
        String usernameOfLiker = userRepo.findById(userId).getName();
        if (usernameSessionMap.containsKey(usernameOfPoster)){
            String message = usernameOfLiker + " liked your post";
            sendMessageToParticularUser(usernameOfPoster, message);
        }

        List<User> friends = friendRepo.findAllByUserId(poster.getId());
        JSONObject jsonObj = new JSONObject();
        jsonObj.append("postId", postId);
        jsonObj.append("likes", post.getLikes());
        String message = jsonObj.toString();
        for (User friend : friends) {
            if (usernameSessionMap.containsKey(friend.getName())){
                sendMessageToParticularUser(friend.getName(), message);
            }
        }
    }


	private void onComment(int userId, int postId, String comm){
        Post post = postRepo.findById(postId);
        Comment comment = new Comment(comm, post);
        commentRepo.save(comment);
        User poster = postRepo.findAuthorByPostId(postId);
        String usernameOfPoster = poster.getName();
        String usernameOfCommenter = userRepo.findById(userId).getName();
        if (usernameSessionMap.containsKey(usernameOfPoster)){
            String message = usernameOfCommenter + " commented this on your post: " + comm;
            sendMessageToParticularUser(usernameOfPoster, message);
        }

        //Give new comment to all online friends
        List<User> friends = friendRepo.findAllByUserId(poster.getId());
        JSONObject jsonObj = new JSONObject();
        jsonObj.append("postId", postId);
        jsonObj.append("commenter", usernameOfCommenter);
        jsonObj.append("comment", comm);
        String message = jsonObj.toString();
        for (User friend : friends) {
            if (usernameSessionMap.containsKey(friend.getName())){
                sendMessageToParticularUser(friend.getName(), message);
            }
        }
    }

    private void sendMessageToParticularUser(String username, String message) {
        try {
            usernameSessionMap.get(username).getBasicRemote().sendText(message);
        } catch (IOException e) {
            logger.info("[DM Exception] " + e.getMessage());
        }
    }

}