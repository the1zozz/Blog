package springBoot.study.blog.config;

import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springBoot.study.blog.properties.JwtProperties;

import java.security.Key;

@Configuration
public class JwtConfig {
    @Autowired
    private JwtProperties jwtProperties;

    @Bean
    public Key jwtSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(jwtProperties.getSecretKey());
        return Keys.hmacShaKeyFor(keyBytes);
    }
}