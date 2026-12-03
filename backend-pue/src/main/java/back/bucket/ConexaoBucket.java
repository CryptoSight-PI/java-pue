
package back.bucket;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsSessionCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;

@Configuration
public class ConexaoBucket {

    @Bean
    public static S3Client conectar() {


        AwsSessionCredentials credenciais = AwsSessionCredentials.create(
	System.getenv("AWS_ACCESS_KEY_ID"),
	System.getenv("AWS_SECRET_ACCESS_KEY"),
	System.getenv("AWS_SESSION_TOKEN")
                       );

        return S3Client.builder()
                .region(Region.US_EAST_1)
                .credentialsProvider(
                        StaticCredentialsProvider.create(credenciais)
                )
                .build();


    }

}
