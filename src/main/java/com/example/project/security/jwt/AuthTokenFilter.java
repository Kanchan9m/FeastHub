package com.example.project.security.jwt;

import com.example.project.security.UserDetailServiceImpl;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class AuthTokenFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private UserDetailServiceImpl userDetailsService;

    private static final Logger logger = LoggerFactory.getLogger(AuthTokenFilter.class);

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        logger.info("JWT filter: method={}, URI={}",
                request.getMethod(), request.getRequestURI());

        try {
            String jwt = parseJwt(request);

            if (jwt == null) {
                logger.warn("No Bearer token found in Authorization header.");
            } else {
                logger.info("Bearer token detected.");

                if (jwtUtils.validateJwtToken(jwt)) {
                    String email = jwtUtils.getUserNameFromJwtToken(jwt);

                    logger.info("JWT validated. Subject/email: {}", email);

                    UserDetails userDetails = userDetailsService.loadUserByUsername(email);

                    logger.info("User loaded successfully: {}", userDetails.getUsername());

                    UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails,
                            null, userDetails.getAuthorities());

                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                    SecurityContextHolder.getContext().setAuthentication(authentication);
                    logger.info("Principal: {}", authentication.getPrincipal());
                    logger.info("Authentication name: {}", authentication.getName());
                    logger.info("Authenticated: {}", authentication.isAuthenticated());
                    logger.info("Authorities: {}", authentication.getAuthorities());

                    logger.info("SecurityContext authentication set.");
                } else {
                    logger.warn("JWT validation failed.");
                    SecurityContextHolder.clearContext();
                }
            }
        } catch (Exception e) {
            SecurityContextHolder.clearContext();
            logger.error("Authentication failed in JWT filter.", e);
        }

        filterChain.doFilter(request, response);
        logger.info("Before proceeding: SecurityContext authentication = {}", SecurityContextHolder.getContext().getAuthentication());
    }

//@Override
//protected void doFilterInternal(
//        HttpServletRequest request,
//        HttpServletResponse response,
//        FilterChain filterChain
//) throws ServletException, IOException {
//
//    logger.debug(
//            "JWT filter: method={}, URI={}",
//            request.getMethod(),
//            request.getRequestURI()
//    );
//
//    try {
//        String jwt = parseJwt(request);
//
//        if (jwt == null) {
//            logger.debug("No Bearer token found.");
//        } else if (jwtUtils.validateJwtToken(jwt)) {
//            String email = jwtUtils.getUserNameFromJwtToken(jwt);
//
//            UserDetails userDetails =
//                    userDetailsService.loadUserByUsername(email);
//
//            UsernamePasswordAuthenticationToken authentication =
//                    new UsernamePasswordAuthenticationToken(
//                            userDetails,
//                            null,
//                            userDetails.getAuthorities()
//                    );
//
//            authentication.setDetails(
//                    new WebAuthenticationDetailsSource()
//                            .buildDetails(request)
//            );
//
//            SecurityContextHolder.getContext()
//                    .setAuthentication(authentication);
//
//            logger.debug("JWT authentication established.");
//        } else {
//            logger.warn("JWT validation failed.");
//            SecurityContextHolder.clearContext();
//        }
//    } catch (Exception e) {
//        SecurityContextHolder.clearContext();
//        logger.error("JWT authentication failed.", e);
//    }
//
//    filterChain.doFilter(request, response);
//}


    private String parseJwt(HttpServletRequest request) {

        String headerAuth = request.getHeader("Authorization");

        if (headerAuth != null && headerAuth.startsWith("Bearer ")) {
            return headerAuth.substring(7);
        }

        return null;
    }


    //    private String parseJwt(HttpServletRequest request) {
//        String jwt = jwtUtils.getJwtFromCookies(request);
//        logger.debug("AuthTokenFilter.java: {}", jwt);
//        return jwt;
//    }
}
