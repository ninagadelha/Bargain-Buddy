package application.S3;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.PutObjectResult;
import com.amazonaws.services.s3.model.S3Object;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

//author: Nate Couture

@org.springframework.stereotype.Service
public class Service {

    private final AmazonS3 s3Client;

    private String failure = "{\"message\":\"failure\"}";
    private String success = "{\"message\":\"success\"}";

    @Autowired
    public Service(AmazonS3 s3Client) {
        this.s3Client = s3Client;
    }

    public String putFile(String bucket, String key, File file) {
        PutObjectRequest putObjectRequest = new PutObjectRequest(bucket, key, file);
        PutObjectResult response = s3Client.putObject(putObjectRequest);
        return response.getETag();
    }

//    //Will output contents of file to controller without loading in memory
//    public File getFile(String bucket, String key) {
//        S3Object s3Object = s3Client.getObject(bucket, key);
//
////         Create a temporary file to store the downloaded object
//        Path tempFilePath = Files.createTempFile(null, key);
//        File tempFile = tempFilePath.toFile();
//
//        // Copy S3 object data to the temp file
//        try (InputStream objectData = s3Object.getObjectContent();
//             FileOutputStream outputStream = new FileOutputStream(tempFile)) {
//            byte[] buffer = new byte[1024];
//            int bytesRead;
//            while ((bytesRead = objectData.read(buffer)) != -1) {
//                outputStream.write(buffer, 0, bytesRead);
//            }
//        }
//        return tempFile;
//    }

    //Deletes an object from a bucket
    public void deleteFile(String bucket, String key) {
        s3Client.deleteObject(bucket, key);
    }
}
