package back.bucket;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;

@Configuration
public class ConexaoBucket {

    @Bean
    public static S3Client conectar() {
        return S3Client.builder()
                .region(Region.US_EAST_1)
                .build();
    }
}