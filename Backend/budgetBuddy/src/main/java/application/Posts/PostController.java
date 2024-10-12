package application.Posts;
import application.S3.*;

import application.Users.UserRepository;
import com.amazonaws.services.s3.AmazonS3;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
//import java.sql.Blob;

import java.io.IOException;
import java.util.List;

@RestController
public class PostController {

    @Autowired
    PostRepository postRepository;

    private final Service S3Service;

    @Autowired
    public PostController(Service s3Service) {
        this.S3Service = s3Service;
    }

    private String bucket = "309-photos-and-videos";
    private String success = "{\"message\":\"Successfully uploaded post\"}";
    private String failure = "{\"message\":\"Failed to upload post.\"}";

    @Autowired
    private UserRepository userRepository;

    @GetMapping(path = "/posts/user")
    List<Post> getAllPosts(@RequestParam int authorId){
        return postRepository.findAllByAuthorId(authorId);
    }

    @PostMapping(path = "/post/create")
    int createPost(@RequestParam("caption") String caption, @RequestParam("authorId") int authorId, @RequestParam("retailerId") int retailerId){
        if (userRepository.findById(authorId) != null && userRepository.findById(retailerId) != null) {
            Post post = new Post(caption, userRepository.findById(authorId), userRepository.findById(retailerId));
            postRepository.save(post);
            return post.getId();
        }
        return -1;
    }
//
//    @GetMapping(path = "/post/image")
//    File getPost(@RequestParam("path") String path){
//        S3Service.getFile(bucket, path);
//        return postRepository.findAllByAuthorId(authorId);
//    }

    @PostMapping(path = "/post/loadImage", consumes = "multipart/form-data")
    String loadImage(@RequestParam("file") MultipartFile file) {
        String response = "";
        try{
            String fileName = file.getOriginalFilename();
            Path tempFilePath = Files.createTempFile(null, file.getOriginalFilename());
            File tempFile = tempFilePath.toFile();  // Convert Path to File
            Files.copy(file.getInputStream(), tempFilePath, StandardCopyOption.REPLACE_EXISTING);
            response = S3Service.putFile(bucket, fileName, tempFile);
            response = fileName;
        }
        catch (Exception e){
            return e.toString();
        }
        return response;
    }

    //
//    @PutMapping(path = "/post/update")
//    String updatePost(@RequestParam("image") MultipartFile image, @RequestParam("caption") String caption, @RequestParam("authorId") int authorId, @RequestParam("retailerId") int retailerId, @RequestParam("postId") int id) {
//        try{
//            postRepository.deleteById(id);
//            addPost(image, caption, authorId, retailerId);
//            return success;
//        }
//        catch (Exception e) {
//            return failure;
//        }
//    }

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
