package application.S3;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.PutObjectResult;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.S3ObjectInputStream;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

//author: Nate Couture

@org.springframework.stereotype.Service
public class Service {

    private final AmazonS3 s3Client;

    @Autowired
    public Service(AmazonS3 s3Client) {
        this.s3Client = s3Client;
    }

    public String putFile(String bucket, String key, File file) {
        PutObjectRequest putObjectRequest = new PutObjectRequest(bucket, key, file);
        PutObjectResult response = s3Client.putObject(putObjectRequest);
        return response.getETag();
    }

    //Will output contents of file to controller with loading in memory
    public File getFile(String bucket, String key) {
        try {
            S3Object s3Object = s3Client.getObject(bucket, key);
            S3ObjectInputStream inputStream = s3Object.getObjectContent();
            Path tempFilePath = Files.createTempFile(null, key);
            File tempFile = tempFilePath.toFile();
            FileOutputStream outputStream = new FileOutputStream(tempFile);

            //Boilerplate file reading
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
            return tempFile;
        }
        catch (AmazonServiceException e) {
            System.out.println("AmazonServiceException: " + e.getMessage());
            return null;
        } catch (FileNotFoundException e) {
            System.out.println("FileNotFoundException");
            return null;
        } catch (IOException e) {
            System.out.println("IO Exception");
            return null;
        }
    }

    //Deletes an object from a bucket
    public void deleteFile(String bucket, String key) {
        s3Client.deleteObject(bucket, key);
    }
}
