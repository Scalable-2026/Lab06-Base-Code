package com.scalable.lab06.security;

import com.scalable.lab06.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    public JwtAuthFilter(JwtService jwtService, UserDetailsService userDetailsService) {
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    // TODO: Implement doFilterInternal
    //
    // Steps:
    // 1. Get the "Authorization" header from the request
    // 2. If the header is null or does not start with "Bearer ", call chain.doFilter() and return
    // 3. Wrap steps 4-6 in a try-catch(Exception) — if anything fails, continue unauthenticated
    // 4. Extract the token: header.substring(7)
    // 5. Extract the username from the token using jwtService.extractUsername(token)
    // 6. If username is not null AND jwtService.isTokenValid(token):
    //    a. Load UserDetails using userDetailsService.loadUserByUsername(username)
    //    b. Create UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities())
    //    c. Set in context: SecurityContextHolder.getContext().setAuthentication(authToken)
    // 7. ALWAYS call chain.doFilter(request, response) at the end — OUTSIDE the try-catch

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        // TODO: Replace this with the implementation described above
        filterChain.doFilter(request, response);
    }
}
