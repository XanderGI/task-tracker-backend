package io.github.xandergi.tasktracker.backend.security.jwt;

import io.github.xandergi.tasktracker.backend.service.InternalJwtService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;

@RequiredArgsConstructor
public class InternalJwtAuthenticationFilter extends BearerTokenAuthenticationFilter {
    private final InternalJwtService internalJwtService;

    @Override
    protected Authentication authenticate(String token) {
        String subject = internalJwtService.parseToken(token);

        return new UsernamePasswordAuthenticationToken(
                subject,
                null,
                List.of(new SimpleGrantedAuthority("ROLE_SERVICE")));
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return !request.getServletPath().startsWith("/internal/");
    }
}