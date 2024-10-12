//package application.S3;
//
//import com.amazonaws.regions.Regions;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import com.amazonaws.services.s3.AmazonS3;
//import com.amazonaws.services.s3.AmazonS3ClientBuilder;
//import com.amazonaws.services.s3.S3ClientOptions;
//import com.amazonaws.services.s3.model.PutObjectRequest;
//
//
//public class Config {
//
//    @Bean
//    public AmazonS3 configureS3Client() {
//        // AWS SDK will automatically use environment variables AWS_ACCESS_KEY_ID and AWS_SECRET_ACCESS_KEY
////        return AmazonS3ClientBuilder
////                .standard()
////                .withRegion(Regions.DEFAULT_REGION) // Default region or use a specific one like Regions.US_EAST_1
////                .build();
//    }
//
