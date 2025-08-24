package com.HelpDesk.MicroserviceUser.Service;


import com.HelpDesk.MicroserviceUser.DTO.LoginRequestDto;
import com.HelpDesk.MicroserviceUser.Model.Token;
import com.HelpDesk.MicroserviceUser.Model.User;
import com.HelpDesk.MicroserviceUser.Repository.TokenRepo;
import com.HelpDesk.MicroserviceUser.Repository.UserRepo;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.token.TokenService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutheticationService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private TokenRepo tokenRepo;

    @Autowired
    private JWTService jwtService;

    public String login(LoginRequestDto loginRequestDto) {
        Authentication authentication= authenticationManager.authenticate(new UsernamePasswordAuthenticationToken
                (loginRequestDto.getUsername(), loginRequestDto.getPassword()));

        if(authentication.isAuthenticated()) {
            User user=userRepo.findUserByUsername(loginRequestDto.getUsername())
                    .orElseThrow(() -> new RuntimeException("User Not Found"));
            String jwtToken= jwtService.generateToken(loginRequestDto.getUsername());
            Token token=Token.builder()
                    .token(jwtToken)
                    .user(user)
                    .isrevoked(false)
                    .build();
            revokeTokens(user);
            tokenRepo.save(token);
            return jwtToken;

        }
        return "failed";
        //throw ExceptionNotAuthorize
    }

    public void revokeTokens(User user) {
        List<Token> validTokens=tokenRepo.findAllTokensByUserId(user.getUserId());
        validTokens.forEach(token -> {
            token.setIsrevoked(true);
        });
        tokenRepo.saveAll(validTokens);
    }

    public String logout(HttpServletRequest request) {
        final String authHeader = request.getHeader("Authorization");
        final String jwt;
        if (authHeader == null ||!authHeader.startsWith("Bearer ")) {
            return "failed";
        }
        jwt = authHeader.substring(7);
        var storedToken = tokenRepo.findByToken(jwt)
                .orElse(null);
        if (storedToken != null) {
            storedToken.setIsrevoked(true);
            tokenRepo.save(storedToken);
            return "success";

        }
        return "null";
    }
}
