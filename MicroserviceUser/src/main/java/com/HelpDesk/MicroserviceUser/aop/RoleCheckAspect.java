package com.HelpDesk.MicroserviceUser.aop;


import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

@Aspect
@Component
public class RoleCheckAspect {

    @Around("@annotation(requireRole)")
    public Object checkRole(ProceedingJoinPoint joinPoint, RequireRole requireRole) throws Throwable {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = attributes.getRequest();

        String rolesHeader = request.getHeader("X-User-Roles");// Trust comes from gateway
        if (rolesHeader == null) {
            throw new AccessDeniedException("Missing roles header");
        }

        Set<String> userRoles = Arrays.stream(rolesHeader.split(","))
                .map(String::trim)
                .collect(Collectors.toSet());

        for (String requiredRole : requireRole.value()) {
            if (userRoles.contains(requiredRole)) {
                return joinPoint.proceed(); // Authorized
            }
        }

        throw new AccessDeniedException("User lacks required role(s): " + Arrays.toString(requireRole.value()));
    }
}
