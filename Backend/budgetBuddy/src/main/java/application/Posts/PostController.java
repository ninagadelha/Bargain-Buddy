package application.Posts;
import application.Posts.Feed.FeedPost;
import application.Posts.Feed.FeedRepository;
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
        //List<Friend> friendList = friendsRepo.findAllById(authorId);
        //Traverse through the friends list and add post to their feed
        if (post != -1){
            for (Friend friend : friendList) {
                FeedPost post = new FeedPost(post, friend.getId());
                feedRepository.save(post);
            }
        }
        else{
            return post;
        }
    }

    //Kept seperate for design choices in next iteration and for ease of demo
    @PostMapping(path = "/post/loadImage", consumes = "multipart/form-data")
    String loadImage(@RequestParam("file") MultipartFile file) {
        return postService.loadImage(file);
    }

    //Has no effect on the feed
    @PutMapping(path = "/post/updateImage")
    String updateImage(@RequestParam("postId") int postId, @RequestParam("file") MultipartFile image) {
        return postService.updateImage(postId, image);
    }

    //Has no effect on the feed
    @PutMapping(path = "/post/updateCaption")
    String updateCaption(@RequestParam("postId") int postId, @RequestParam("caption") String caption) {
            return postService.updateCaption(postId, caption);
    }
    //Should affect the feed
    @DeleteMapping(path = "/post/delete")
    String deletePost(@RequestParam("postId") int postId){
        //Will remove the post from all other users feeds
        feedRepository.deleteAllByPostId(postId);
        return postService.deletePost(postId);
    }
}
