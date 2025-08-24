package com.projet.api_gateway.filter;


import com.projet.api_gateway.dto.UserDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.web.server.ServerWebExchange;


@Component
public class AuthenticationFilter extends AbstractGatewayFilterFactory<AuthenticationFilter.Config> {

    @Autowired
    private WebClient.Builder webClientBuilder;

    @Autowired
    private RouteValidator routeValidator;


    public AuthenticationFilter() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return ((exchange, chain) -> {
            if (routeValidator.isSecured.test(exchange.getRequest())) {
                //header contains token or not
                if (!exchange.getRequest().getHeaders().containsKey(HttpHeaders.AUTHORIZATION)) {
                    throw new RuntimeException("missing authorization header");
                }

                String authHeader = exchange.getRequest().getHeaders().get(HttpHeaders.AUTHORIZATION).get(0);
                if (authHeader.startsWith("Bearer ")) {
                    authHeader = authHeader.substring(7); // remove "Bearer "
                }

                return webClientBuilder.build()
                        .get()
                        .uri("http://USER-SERVICE/auth/validate?token=" + authHeader)
                        .retrieve()
                        .bodyToMono(UserDto.class)
                        .flatMap(userDto -> {
                            ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
                                    .header("X-User-Id", String.valueOf(userDto.getUserId()))
                                    .header("X-Username", userDto.getUsername())
                                    .header("X-User-Roles",userDto.getStringRoles())
                                    .build();
                            ServerWebExchange mutatedExchange = exchange.mutate().request(mutatedRequest).build();
                            return chain.filter(mutatedExchange);
                        })
                        .onErrorResume(e -> {
                            System.out.println("invalid access...!");
                            e.printStackTrace();
                            throw new RuntimeException("un authorized access to application");
                        });
            }
            return chain.filter(exchange);
        });
    }

    public static class Config {

    }
    }

