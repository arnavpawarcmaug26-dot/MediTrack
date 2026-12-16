package com.meditrack.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;

import com.meditrack.security.JwtAuthenticationFilter;

import org.springframework.security.web.authentication.session.NullAuthenticatedSessionStrategy;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            // Store CSRF token in a stateless XSRF-TOKEN cookie instead of HttpSession
        .csrf(csrf -> csrf
        	    .csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse())
        	    .csrfTokenRequestHandler(new CsrfTokenRequestAttributeHandler())
        	    .sessionAuthenticationStrategy(new NullAuthenticatedSessionStrategy())
        	    .ignoringRequestMatchers("/api/**")
        	)

            // JWT-based stateless authentication
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )

            // Authorization rules
            .authorizeHttpRequests(auth -> auth
            .requestMatchers(
            		"/",
            		"/login",
            		"/signup",
            		"/api/auth/login",
            		"/error",
            		"/css/**",
            		"/js/**",
            		"/images/**"
            ).permitAll()

                .requestMatchers("/admin/**").hasRole("ADMIN")
                .requestMatchers("/staff/**").hasRole("STAFF")

                .anyRequest().authenticated()
            )

            // Disable default form login
            .formLogin(form -> form.disable())

            // Logout configuration (clears both JWT and CSRF cookies)
            .logout(logout -> logout
                .logoutUrl("/logout")
                .addLogoutHandler((request, response, authentication) -> {
                    response.addHeader(
                        HttpHeaders.SET_COOKIE,
                        "MEDI_TRACK_TOKEN=; Path=/; Max-Age=0; HttpOnly; SameSite=Lax"
                    );
                    response.addHeader(
                        HttpHeaders.SET_COOKIE,
                        "XSRF-TOKEN=; Path=/; Max-Age=0; SameSite=Lax"
                    );
                })
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            )

            // Handle unauthorized and forbidden requests
            .exceptionHandling(exception -> exception
            		.accessDeniedHandler((request, response, ex) -> {

            		    System.out.println("ACCESS DENIED");
            		    System.out.println("Request URI: " + request.getRequestURI());

            		    String path = request.getServletPath();

            		    if ("GET".equals(request.getMethod()) &&
            		            (path.startsWith("/admin/") ||
            		             path.startsWith("/staff/"))) {

            		        response.sendRedirect(
            		                request.getContextPath() + "/login");

            		    } else {

            		        response.sendError(403, "Access Denied");
            		    }
            		})

                .authenticationEntryPoint((request, response, ex) -> {
                    if (request.getRequestURI().startsWith("/api/")) {
                        response.sendError(401, "Unauthorized");
                    } else {
                        response.sendRedirect("/login");
                    }
                })
            )

            // JWT authentication filter
            .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}