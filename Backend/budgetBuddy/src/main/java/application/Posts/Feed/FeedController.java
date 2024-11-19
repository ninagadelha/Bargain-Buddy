package application.Posts.Feed;

import application.Collection.RetailerInventory.RetailerItem;
import application.Posts.Post;
import application.Posts.PostDTO;
import application.Posts.PostService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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


    @Operation(summary = "Get all FeedPosts")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved feed",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = FeedPost.class))),
    })
    @GetMapping(path = "/getFeedPosts")
    List<FeedPost> getFeed(){
        return feedRepository.findAll();
    }

    @Operation(summary = "Get all posts in user's feed",
            description = "Gets all posts that the user should receive upon next login")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200",
                    description = "Successfully retrieved items",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = PostDTO.class))),
            @ApiResponse(responseCode = "404",
                    description = "User not found",
                    content = @Content)
    })
    @GetMapping(path = "/getFeed")
    List<PostDTO> getFeed(@RequestParam("userId") int userId){
        List<Post> feed = feedRepository.findAllPostsByRecipientId(userId);
        //May need to change this to string implementation
        List<PostDTO> postList = new ArrayList<>();
        // convert the feed to a string
        if(feed != null && !feed.isEmpty()) {
            for (Post post : feed) {
                //Remove post from feed database
                feedRepository.deleteByPostId(post.getId());
                PostDTO postData = postService.getPostById(post.getId());
                postList.add(postData);
            }
        }
        return postList;
    }
}
