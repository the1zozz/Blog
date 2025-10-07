package springBoot.study.blog.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import springBoot.study.blog.dto.JWTAuthResponse;
import springBoot.study.blog.dto.LoginUserDto;
import springBoot.study.blog.dto.RegisterUserDto;
import springBoot.study.blog.services.LoginAuthService;
@RequiredArgsConstructor
@RestController
@Slf4j
@RequestMapping("/api/auth")
public class LoginAuthController {

    private final LoginAuthService loginAuthService;

    @PostMapping(value = {"/login" , "/signin"})
    public ResponseEntity<JWTAuthResponse> login( @RequestBody LoginUserDto loginDto,
                                                  HttpServletRequest request) {
        String ip = request.getRemoteAddr();
        log.info("Received login attempt for user: {} from IP: {}", loginDto.email(), ip);
        String userAgent = request.getHeader("User-Agent");
        JWTAuthResponse response = loginAuthService.login(loginDto,ip,userAgent);
        log.info("Authentication successful for user: {}.", loginDto.email());
        return ResponseEntity.ok(response);
    }

    @PostMapping(value = {"signup" , "register"})
    public ResponseEntity<String> register(@RequestBody RegisterUserDto registerDto) {
        String response = loginAuthService.signUp(registerDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
