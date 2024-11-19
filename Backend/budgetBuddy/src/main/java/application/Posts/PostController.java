package application.Posts;
import application.Collection.RetailerInventory.RetailerItem;
import application.Friends.Friends;
import application.Friends.FriendsRepository;
import application.Posts.Engagements.Comment;
import application.Posts.Engagements.CommentRepository;
import application.Posts.Feed.FeedController;
import application.Posts.Feed.FeedPost;
import application.Posts.Feed.FeedRepository;
import application.Users.User;
import application.Users.UserRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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
    @Operation(summary = "Get a post by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved post",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = PostDTO.class))),
            @ApiResponse(responseCode = "404",
                    description = "Post not found",
                    content = @Content)
    })
    @GetMapping(path = "/post")
    PostDTO getPostByIdHelper(@RequestParam("postId") int postId){
        return postService.getPostById(postId);
    }



    @Operation(summary = "Create a Post",
            description = "Create a post with an optional image")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved items",
                    content = @Content),
            @ApiResponse(responseCode = "400",
                    description = "Some parameter input is invalid",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "User or retailer not found",
                    content = @Content)
    })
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



//    String loadImage(@RequestParam("file") MultipartFile file) {
//        return postService.loadImage(file);
//    }

    @Operation(summary = "Update post image")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully updated post image",
                    content = @Content),
            @ApiResponse(responseCode = "400",
                    description = "Invalid file format",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Post not found",
                    content = @Content)
    })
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


    @Operation(summary = "Update post caption")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully updated post caption",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Post not found",
                    content = @Content)
    })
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

    @Operation(summary = "Delete post")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully deleted post",
                    content = @Content),
            @ApiResponse(responseCode = "404",
                    description = "Post not found",
                    content = @Content)
    })
    //Should affect the feed
    @DeleteMapping(path = "/post/delete")
    String deletePost(@RequestParam("postId") int postId){
        //Will remove the post from all other users feeds
        commentRepository.deleteAllByPostId(postId);
        feedRepository.deleteAllByPostId(postId);
        return postService.deletePost(postId);
    }

}
