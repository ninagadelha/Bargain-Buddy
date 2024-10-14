package application.S3;

import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config {

    AWSCredentials credentials = new AWSCredentials() {
        @Override
        public String getAWSAccessKeyId() {
            return System.getenv("AWS_ACCESS_KEY_ID");
        }

        @Override
        public String getAWSSecretKey() {
            return System.getenv("AWS_SECRET_KEY");
        }
    };

    @Bean
    public AmazonS3 configS3Client() {
        return AmazonS3ClientBuilder.standard().withCredentials(new AWSStaticCredentialsProvider(credentials))
                .withRegion(Regions.US_EAST_2).build();
    }

}

