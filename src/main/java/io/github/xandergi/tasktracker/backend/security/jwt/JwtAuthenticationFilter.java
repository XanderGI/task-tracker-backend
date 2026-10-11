package io.github.xandergi.tasktracker.backend.security.jwt;

import io.github.xandergi.tasktracker.backend.service.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

@RequiredArgsConstructor
public class JwtAuthenticationFilter extends BearerTokenAuthenticationFilter {
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    @Override
    protected Authentication authenticate(String token) {
        String email = jwtService.parseToken(token);
        UserDetails userDetails = userDetailsService.loadUserByUsername(email);

        return new UsernamePasswordAuthenticationToken(
                userDetails, null, userDetails.getAuthorities());

    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return request.getServletPath().startsWith("/internal/");
    }
}