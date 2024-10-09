package application.Posts;

import application.Users.User;
import application.Users.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.sql.Blob;

import java.io.IOException;
import java.util.List;

@RestController
public class PostController {

    @Autowired
    PostRepository postRepository;

    private String success = "{\"message\":\"Successfully uploaded post\"}";
    private String failure = "{\"message\":\"Failed to upload post.\"}";

    @Autowired
    private UserRepository userRepository;

    @GetMapping(path = "/posts/user")
    List<Post> getAllPosts(@RequestParam User user){
        return postRepository.findAllByAuthor(user);
    }

    @PostMapping(path = "/post/create")
    String addPost(@RequestParam("image") MultipartFile image, @RequestParam("caption") String caption, @RequestParam("authorId") int authorId, @RequestParam("retailerId") int retailerId) {
        try{
            byte[] bytes = image.getBytes();
            Blob imageBlob = new javax.sql.rowset.serial.SerialBlob(bytes);
            Post post = new Post(imageBlob, caption, userRepository.findById(authorId), userRepository.findById(retailerId));
            if (!userRepository.existsByName(post.getAuthor().getName())){
                return failure;
            }
            postRepository.save(post);
            return success;
        }
        catch (Exception e) {
            return failure;
        }
    }

    @PutMapping(path = "/post/update")
    String updatePost(@RequestParam("image") MultipartFile image, @RequestParam("caption") String caption, @RequestParam("authorId") int authorId, @RequestParam("retailerId") int retailerId, @RequestParam("postId") int id) {
        try{
            postRepository.deleteById(id);
            addPost(image, caption, authorId, retailerId);
            return success;
        }
        catch (Exception e) {
            return failure;
        }
    }

    @DeleteMapping(path = "/post/delete")
    String deletePost(@RequestParam int id){
        try{
            postRepository.deleteById(id);
            return success;
        }
        catch (Exception e) {
            return failure;
        }
    }
}
