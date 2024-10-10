package application.S3;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import com.amazonaws.services.s3.S3ClientOptions;
import com.amazonaws.services.s3.model.PutObjectRequest;

public class Service {

    private final AmazonS3 s3Client;

    private String failure = "{\"message\":\"failure\"}";
    private String success = "{\"message\":\"success\"}";
    private String bucket = "309-photos-and-videos";

    public Service(AmazonS3 s3Client) {
        this.s3Client = s3Client;
    }

    public String putFile(String bucketName, String key, String file) {
        PutObjectRequest putObjectRequest = new PutObjectRequest(bucket, file, success);
        s3Client.putObject(putObjectRequest);
        return success;
    }
}
