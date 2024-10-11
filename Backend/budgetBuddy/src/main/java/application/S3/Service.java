//package application.S3;
//
//import com.amazonaws.services.s3.AmazonS3;
//import com.amazonaws.services.s3.AmazonS3ClientBuilder;
//import com.amazonaws.services.s3.S3ClientOptions;
//import com.amazonaws.services.s3.model.PutObjectRequest;
//import org.springframework.beans.factory.annotation.Autowired;
//
//public class Service {
//
//    private final AmazonS3 s3Client;
//
//    private String failure = "{\"message\":\"failure\"}";
//    private String success = "{\"message\":\"success\"}";
//
//
//    public Service(AmazonS3 s3Client) {
//        this.s3Client = s3Client;
//    }
//
//    public String putFile(String bucket, String key, String file) {
//        PutObjectRequest putObjectRequest = new PutObjectRequest(bucket, key, file);
//      PutObjectResponse response = s3Client.putObject(putObjectRequest);
//        return success;
//    }
//}
