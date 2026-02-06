package backend.casinoproject.services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Service
public class JwtService {

    private final String secret;
    private SecretKey secretKey;

    public JwtService(@Value("${jwt.secret}") String secret) {
        this.secret = secret;
    }

    @PostConstruct
    public void init(){
        byte[] keyBytes = Base64.getDecoder().decode(secret);
        this.secretKey = Keys.hmacShaKeyFor(keyBytes);
    }

    public Claims parse(String token) {
        System.out.println(token);
        System.out.println(Base64.getEncoder().encodeToString(secretKey.getEncoded()));
        System.out.println(secretKey.toString());
        try{
            return Jwts.parserBuilder().setSigningKey(secretKey).build().parseClaimsJws(token).getBody();
        }catch(ExpiredJwtException e){
            throw new RuntimeException("JWT expired");
        }catch(JwtException e){
            throw new RuntimeException("JWT not valid");
        }
    }
}
