package springBoot.study.blog.services.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import springBoot.study.blog.dto.JWTAuthResponse;
import springBoot.study.blog.dto.LoginUserDto;
import springBoot.study.blog.dto.RegisterUserDto;
import springBoot.study.blog.enums.UserRole;
import springBoot.study.blog.exception.BlogAPIException;
import springBoot.study.blog.models.Role;
import springBoot.study.blog.models.User;
import springBoot.study.blog.repository.RoleRepository;
import springBoot.study.blog.repository.UserRepository;
import springBoot.study.blog.security.JwtTokenProvider;
import springBoot.study.blog.services.LoginAuthService;

import java.util.Set;
@RequiredArgsConstructor
@Service
@Slf4j

public class LoginAuthServiceImpl implements LoginAuthService {
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserDetailsServiceImpl userDetailsService;

    @Override
    @Transactional
    public JWTAuthResponse login(LoginUserDto loginDto, String ip, String userAgent) {
        log.info("Authentication attempt for phone: {} from IP: {} UA: {}", loginDto.email(), ip, userAgent);
        User user = loadUserOrFail(loginDto.email());
        performAuthentication(loginDto, user);
        String token = jwtTokenProvider.generateToken(user);
        return JWTAuthResponse.builder()
                .token(token)
                .message("Login successful")
                .build();
    }

    @Override
    public String signUp(RegisterUserDto input) {
        UserRole roleName = input.isAdmin() ? UserRole.ADMIN : UserRole.USER;
        log.info("Attempting to register user: {} (phone: {}) as {}", input.name(), input.phoneNumber(), roleName);
        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new IllegalStateException("Role not found: " + roleName));
        if(userRepository.existsByEmail(input.email())){
            throw new BlogAPIException(HttpStatus.BAD_REQUEST , "Email Already Exists");
        }
        if (userRepository.existsByPhoneNumber(input.phoneNumber())) {
            log.warn("Registration failed: phone number {} already registered", input.phoneNumber());
            throw new BlogAPIException(HttpStatus.BAD_REQUEST, "phone number already registered");
        }
        User user = User.builder()
                .name(input.name())
                .email(input.email())
                .phoneNumber(input.phoneNumber())
                .password(passwordEncoder.encode(input.password()))
                .roles(Set.of(role))
                .build();
        log.info("User {} created, saving to repository", input.email());
        userRepository.save(user);
        log.info("User {} registered successfully", input.email());
        return "User registered successfully";
    }
    private User loadUserOrFail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> {
                    log.warn("Authentication failed: user with email {} not found", email);
                    return new BlogAPIException(HttpStatus.BAD_REQUEST , "Bad_credentials");
                });
    }
    private void performAuthentication(LoginUserDto input, User user) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(input.email(), input.password())
            );
        } catch (Exception e) {
            log.warn("Failed login attempt for user {}", input.email());
            throw new BlogAPIException(HttpStatus.BAD_REQUEST , "Bad_credentials");
        }
    }
}
