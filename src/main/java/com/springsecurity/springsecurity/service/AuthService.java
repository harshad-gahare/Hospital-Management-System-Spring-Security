package com.springsecurity.springsecurity.service;

import com.springsecurity.springsecurity.dto.LoginRequestDto;
import com.springsecurity.springsecurity.dto.LoginResponseDto;
import com.springsecurity.springsecurity.dto.RefreshTokenRequestDto;
import com.springsecurity.springsecurity.dto.SignupResponseDto;
import com.springsecurity.springsecurity.entity.RefreshToken;
import com.springsecurity.springsecurity.entity.User;
import com.springsecurity.springsecurity.repository.UserRepository;
import com.springsecurity.springsecurity.security.AuthUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RefreshTokenService refreshTokenService;

    public SignupResponseDto signup(LoginRequestDto signupRequestDto) {
        User user = userRepository.findByUsername(signupRequestDto.getUsername()).orElse(null);
        if(user != null) throw new IllegalArgumentException("User already exist!");

        user = userRepository.save(User.builder()
                .username(signupRequestDto.getUsername())
                .password(passwordEncoder.encode(signupRequestDto.getPassword()))
                .build()
        );

        return new SignupResponseDto(user.getId(), user.getUsername());
    }

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
        );

        User user = (User) authentication.getPrincipal();

        String accessToken = authUtil.generateAccessToken(user);
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user.getUsername());

        return new LoginResponseDto(accessToken, refreshToken.getToken(), user.getId());
    }

    public LoginResponseDto refreshToken(RefreshTokenRequestDto refreshTokenRequestDto) {
        log.info("Requesting new JWT token with refresh token: {}", refreshTokenRequestDto.getRefreshToken());

        RefreshToken verifiedToken = refreshTokenService.verifyRefreshToken(refreshTokenRequestDto.getRefreshToken());

        User user = User.builder()
                .username(verifiedToken.getUser().getUsername())
                .password(verifiedToken.getUser().getPassword())
                .id(verifiedToken.getUser().getId())
                .build();

        String newAccessToken = authUtil.generateAccessToken(user);
        RefreshToken newRefreshToken = refreshTokenService.rotateRefreshToken(verifiedToken);

        return new LoginResponseDto(newAccessToken, newRefreshToken.getToken(), user.getId());
    }
}
