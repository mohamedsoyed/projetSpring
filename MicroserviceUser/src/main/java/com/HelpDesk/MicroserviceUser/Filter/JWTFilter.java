/*package com.HelpDesk.MicroserviceUser.Filter;


import com.HelpDesk.MicroserviceUser.Model.MyUserDetails;
import com.HelpDesk.MicroserviceUser.Service.JWTService;
import com.HelpDesk.MicroserviceUser.Service.UserDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collection;
import java.util.List;


public class JWTFilter extends OncePerRequestFilter {

    @Autowired
    private JWTService jwtService;

    @Autowired
    private UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response , FilterChain filterchain) throws ServletException, IOException {

        String authHeader=request.getHeader("Authorization");
        String username=null;
        String jwtToken=null;

        if(authHeader!=null && authHeader.startsWith("Bearer ")){

            jwtToken=authHeader.substring(7);
            username=jwtService.extractUsername(jwtToken);

            if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null){

                MyUserDetails userDetails=userDetailsService.loadUserByUsername(username);

             if(jwtService.isValid(jwtToken,userDetails)){
                 Collection<? extends GrantedAuthority> authorities=userDetails.getAuthorities();

                 UsernamePasswordAuthenticationToken token=new UsernamePasswordAuthenticationToken(userDetails, null, authorities);
                 token.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                 SecurityContextHolder.getContext().setAuthentication(token);
             }
            }
        }
        filterchain.doFilter(request, response);

    }


}*/
