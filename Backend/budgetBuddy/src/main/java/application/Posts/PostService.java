package application.Posts;

import application.S3.Service;
import application.Users.UserRepository;
import com.amazonaws.AmazonServiceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.sql.Time;


@org.springframework.stereotype.Service
public class PostService {

        @Autowired
        PostRepository postRepository;

        private final Service S3Service;

        @Autowired
        public PostService(Service s3Service) {
            this.S3Service = s3Service;
        }

        private String bucket = "309-photos-and-videos";
        private String successDelete = "{\"message\":\"Successfully deleted post.\"}";
        private String failureDelete = "{\"message\":\"Failed to delete post.\"}";

        @Autowired
        private UserRepository userRepository;

//    Multipart request that gives an image and post data
//    For getting one post by postId that may or may not have an image attached
//    Requires shift in DTO class
//    @GetMapping(path = "/post/mp")
//    ResponseEntity<MultiValueMap<String, Object>> getPostById(@RequestParam("postId") int postId){
//        if (postRepository.existsPostById(postId)){
//            //Setup post data
//            Post post = postRepository.findById(postId);
//            PostDTO dto = new PostDTO(post.getId(), post.getCaption(), post.getAuthor().getId(), post.getRetailer().getId());
//            File file = null;
//            MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
//            body.add("post", dto);
//
//            String path = post.getImagePath();
//            if (path.compareTo("") != 0) {
//                file = S3Service.getFile(bucket, path);
//                HttpHeaders imageHeaders = new HttpHeaders();
//                imageHeaders.setContentType(MediaType.IMAGE_JPEG);  // Adjust based on your image type (PNG, JPEG, etc.)
//                HttpEntity<FileSystemResource> imageEntity = new HttpEntity<>(new FileSystemResource(file), imageHeaders);
//                body.add("image", imageEntity);
//            }
//            else{
//                body.add("image", null);
//            }
//
//            return ResponseEntity.ok()
//                    .contentType(MediaType.MULTIPART_FORM_DATA)
//                    .body(body);
//        }
//        else{
//            return null;
//        }
//    }

        //What's nice about this is you only need one request to obtain all information on a post object
        //Alternatively, methods with raw binaries and multipart required or more than one required
        //Next iteration may change

        public PostDTO getPostById(int postId){
            if (postRepository.existsPostById(postId)) {
                //Setup post data
                Post post = postRepository.findById(postId);
                PostDTO dto = new PostDTO(post.getId(), post.getCaption(), post.getAuthor().getId(), post.getRetailer().getId());

                String path = post.getImagePath();
                if (path.compareTo("") != 0) {
                    File file = S3Service.getFile(bucket, path);
                    dto.setBase64(file);
                }
                return dto;
            }
            else{
                return null;
            }
        }

//    @GetMapping(path = "/posts/user")
//    List<Post> getAllPosts(@RequestParam int authorId){
//        return postRepository.findAllByAuthorId(authorId);
//    }

        public int createPost(MultipartFile file, String caption, int authorId, int retailerId){
            if (userRepository.findById(authorId) != null && userRepository.findById(retailerId) != null) {
                Time time = new Time(System.currentTimeMillis());
                Post post = new Post(caption, userRepository.findById(authorId), userRepository.findById(retailerId), time);
                if (file != null) {
                    String path = loadImage(file);
                    post.setImagePath(path);
                }
                postRepository.save(post);
                return post.getId();
            }
            return -1;
        }

        //Kept seperate for design choices in next iteration and for ease of demo
        public String loadImage(MultipartFile file) {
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


        public String updateImage(int postId, MultipartFile image) {
            try{
                Post post = postRepository.findById(postId);
                String prevPath = post.getImagePath();
                String currPath = loadImage(image);
                post.setImagePath(currPath);
                postRepository.save(post);
                if (prevPath != null && prevPath.compareTo("") != 0 ) {
                    S3Service.deleteFile(bucket, prevPath);
                }
                return "Updated Image successfully";
            }
            catch (Exception e) {
                return "Updated Image failed";
            }
        }

        public String updateCaption(int postId, String caption) {
            Post post = postRepository.findById(postId);
            if (post != null) {
                post.setCaption(caption);
                postRepository.save(post);
                return "Updated Caption Successfully";
            }
            else{
                return "Could not find post";
            }
        }


        public String deletePost(int postId){
            try{
                //Wipes both the database version of post and the image from S3 bucket.
                String path = postRepository.findById(postId).getImagePath();
                S3Service.deleteFile(bucket, path);
                //Get path and delete photo from bucket
                postRepository.deleteById(postId);
                return successDelete;
            }
            catch (AmazonServiceException e) {
                return e.getErrorMessage();
            }
            catch (Exception e){
                return failureDelete;
            }
        }
}
