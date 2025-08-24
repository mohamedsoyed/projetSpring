package com.HelpDesk.MicroserviceUser.Service;


import com.HelpDesk.MicroserviceUser.DTO.UserDto;
import com.HelpDesk.MicroserviceUser.Model.MyUserDetails;
import com.HelpDesk.MicroserviceUser.Model.User;
import com.HelpDesk.MicroserviceUser.Repository.TokenRepo;
import com.HelpDesk.MicroserviceUser.mappers.UserMapper;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.HelpDesk.MicroserviceUser.Service.UserDetailsService;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import jakarta.servlet.http.HttpServletRequest;


import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.springframework.beans.factory.annotation.Value;
import jakarta.annotation.PostConstruct;

@Service
public class JWTService {

    @Value("${jwt.secret}")
    private String secret;

    private SecretKey key;

    @PostConstruct
    public void init() {
        key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private TokenRepo tokenRepo;

    @Autowired
    private UserMapper userMapper;

    public String generateToken(String username){
        Map<String,Object> claims=new HashMap<>();
        return Jwts.builder().claims().add(claims).subject(username).issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+1000*60*60)).and().signWith(key).compact();
    }

    private Key getKey() {
        return key;
    }

    public boolean isValid(String jwtToken, MyUserDetails userDetails) {
        final String username=extractUsername(jwtToken);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(jwtToken) );
    }
    private boolean isTokenExpired(String token) {
        final Date expiration = extractClaim(token, Claims::getExpiration);
        return expiration.before(new Date());
    }
    public String extractUsername(String jwtToken) {
        return (extractClaim(jwtToken ,Claims::getSubject));
    }
    private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims=extractAllClaims(token);
        return claimsResolver.apply(claims);
    }
    private Claims extractAllClaims(String token) {
        return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
    }


    public UserDto authenticateAndSetContext(String jwtToken, HttpServletRequest request) {
        String username = extractUsername(jwtToken);
        if (username != null) {
            MyUserDetails userDetails = userDetailsService.loadUserByUsername(username);
            var isTokenValid=tokenRepo.findByToken(jwtToken)
                    .map(t->t.getIsrevoked()!=true)
                    .orElse(false);
            if (isValid(jwtToken, userDetails) && isTokenValid) {
                UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities());
                token.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(token);
                return userMapper.fromCustomUserDetailsToDto(userDetails);
            } else {
                throw new RuntimeException("Invalid JWT token");
            }
        } else {
            throw new RuntimeException("Invalid JWT token");
        }
    }
}
