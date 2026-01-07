package backend.casinoprojectauth.services;

import backend.casinoprojectauth.DTO.AuthRequest;
import backend.casinoprojectauth.DTO.AuthResponse;
import backend.casinoprojectauth.DTO.RegisterRequest;
import backend.casinoprojectauth.models.User;
import backend.casinoprojectauth.repositories.UserSecurityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthService {
    private final UserSecurityRepository userSecurityRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserEventProducer userEventProducer;
    @Autowired
    public AuthService(UserSecurityRepository userSecurityRepository, PasswordEncoder passwordEncoder, JwtService jwtService, AuthenticationManager authenticationManager,UserEventProducer userEventProducer) {
        this.userSecurityRepository = userSecurityRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.userEventProducer = userEventProducer;
    }

    public AuthResponse register(RegisterRequest request){
        if(userSecurityRepository.existsByUsername(request.getUsername())){
            return new AuthResponse("Username is already in use");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER");
        user.setCreatedAt(LocalDateTime.now());
        userSecurityRepository.save(user);
        try{
            userEventProducer.sendUserCreated(user);
        } catch (Exception e){
            System.out.println("Kafka event user.created failed");
            e.printStackTrace();
        }
        String token = jwtService.generateToken(user);
        return new AuthResponse(token);
    }

    public AuthResponse authenticate(AuthRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        User user = userSecurityRepository
                .findByUsername(request.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtService.generateToken(user);
        return new AuthResponse(token);
    }
}
