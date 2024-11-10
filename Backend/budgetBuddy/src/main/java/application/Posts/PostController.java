package application.Posts;
import application.Friends.Friends;
import application.Friends.FriendsRepository;
import application.Posts.Engagements.Comment;
import application.Posts.Engagements.CommentRepository;
import application.Posts.Feed.FeedController;
import application.Posts.Feed.FeedPost;
import application.Posts.Feed.FeedRepository;
import application.Users.User;
import application.Users.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;


//This controller relies upon a service class.
@RestController
public class PostController {

    @Autowired
    private PostService postService;
    @Autowired
    private PostRepository postRepository;
    @Autowired
    private FeedRepository feedRepository;
    @Autowired
    private FriendsRepository friendsRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CommentRepository commentRepository;

    //What's nice about this is you only need one request to obtain all information on a post object
    //Alternatively, methods with raw binaries and multipart required or more than one required
    //Next iteration may change
    @GetMapping(path = "/post")
    PostDTO getPostByIdHelper(@RequestParam("postId") int postId){
        return postService.getPostById(postId);
    }


    @PostMapping(path = "/post/create")
    int createPost(@RequestParam(name = "file", required = false) MultipartFile file, @RequestParam("caption") String caption, @RequestParam("authorId") int authorId, @RequestParam("retailerId") int retailerId){
        int post = postService.createPost(file, caption, authorId, retailerId);
        List<User> friends = friendsRepository.findAllByUserId(authorId);

        if (post != -1){
			for(User friend: friends) {
                FeedPost feedPost = new FeedPost(postRepository.findById(post), friend);
                feedRepository.save(feedPost);
            }
		}
        //List<Friend> friendList = friendsRepo.findAllById(authorId);
        //Traverse through the friends list and add post to their feed
        return post;
    }

    //Kept seperate for design choices in next iteration and for ease of demo
    @PostMapping(path = "/post/loadImage", consumes = "multipart/form-data")
    String loadImage(@RequestParam("file") MultipartFile file) {
        return postService.loadImage(file);
    }

    //Has no effect on the feed
    @PutMapping(path = "/post/updateImage")
    String updateImage(@RequestParam("postId") int postId, @RequestParam("file") MultipartFile image) {
        String currPath = postService.updateImage(postId, image);
        List<FeedPost> list = feedRepository.findAllFeedPostByPostId(postId);
        for (FeedPost feedPost : list) {
            feedPost.getPost().setImagePath(currPath);
            feedRepository.save(feedPost);
        }
        return currPath;
    }

    //Has no effect on the feed
    @PutMapping(path = "/post/updateCaption")
    String updateCaption(@RequestParam("postId") int postId, @RequestParam("caption") String caption) {
        String response = postService.updateCaption(postId, caption);
        List<FeedPost> list = feedRepository.findAllFeedPostByPostId(postId);
        for (FeedPost feedPost : list) {
            feedPost.getPost().setCaption(caption);
            feedRepository.save(feedPost);
        }
        return response;
    }

    //Should affect the feed
    @DeleteMapping(path = "/post/delete")
    String deletePost(@RequestParam("postId") int postId){
        //Will remove the post from all other users feeds
        commentRepository.deleteAllByPostId(postId);
        feedRepository.deleteAllByPostId(postId);
        return postService.deletePost(postId);
    }

}
