package springBoot.study.blog.services;

import springBoot.study.blog.dto.JWTAuthResponse;
import springBoot.study.blog.dto.LoginUserDto;
import springBoot.study.blog.dto.RegisterUserDto;

public interface LoginAuthService {
     JWTAuthResponse login(LoginUserDto loginDto , String ip , String userAgent);
     String signUp(RegisterUserDto registerDto);

}
