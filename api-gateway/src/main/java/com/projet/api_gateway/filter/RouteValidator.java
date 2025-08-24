package com.projet.api_gateway.filter;


import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.function.Predicate;

@Component
public class RouteValidator {


    public static final List<String> openApiEndpoints= List.of(
            "/api/employee/login"
            ,"/api/employee/register",
            "/auth/validate"
    );

    public Predicate<ServerHttpRequest> isSecured =
            request -> openApiEndpoints
                    .stream()
                    .noneMatch(uri -> request.getURI().getPath().contains(uri));
    /*isSecured is a Predicate — a function that takes a ServerHttpRequest and returns a boolean (true or false).
    * */
}
