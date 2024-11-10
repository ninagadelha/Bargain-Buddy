package application.Posts.Feed;

import application.Posts.Post;
import application.Posts.PostDTO;
import application.Posts.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;

@RestController
public class FeedController {

    @Autowired
    private FeedRepository feedRepository;
    @Autowired
    private PostService postService;


    //Really the only thing that user needs is their feed refreshed, all other actions occur through Post.
    @GetMapping(path = "/getFeed")
    List<PostDTO> getFeed(@RequestParam("userId") int userId){
        List<Post> feed = feedRepository.findAllPostsByRecipientId(userId);
        //May need to change this to string implementation
        List<PostDTO> postList = new ArrayList<>();
        // convert the feed to a string
        if(feed != null && !feed.isEmpty()) {
            for (Post post : feed) {
                PostDTO postData = postService.getPostById(post.getId());
                postList.add(postData);
            }
        }
        return postList;
    }
}
