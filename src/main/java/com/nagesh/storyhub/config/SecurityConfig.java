package com.nagesh.storyhub.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.nagesh.storyhub.service.CustomUserDetailsService;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
	@Autowired
	private CustomUserDetailsService userDetailsService;
	@Autowired
	private JwtFilter jwtfilter;

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {

	    httpSecurity
	        .csrf(csrf -> csrf.disable())
	        .headers(headers -> headers.frameOptions(frame -> frame.disable()))

	        .authorizeHttpRequests(auth -> auth

	                // Public endpoints
	                .requestMatchers(
	                        "/api/auth/**",
	                        "/h2-console/**",
	                        "/api/files/**",
	                        "/swagger-ui/**",
	                        "/v3/api-docs/**",
	                        "/swagger-ui.html"
	                ).permitAll()

	                // Admin endpoints
	                .requestMatchers("/api/admin/**")
	                .hasRole("ADMIN")

	                // Post creation
	                .requestMatchers(HttpMethod.POST, "/api/posts/**")
	                .hasAnyRole("WRITER", "ADMIN")

	                // All other requests require authentication
	                .anyRequest().authenticated()
	        )

	        .sessionManagement(session ->
	                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
	        )

	        .addFilterBefore(jwtfilter, UsernamePasswordAuthenticationFilter.class);

	    return httpSecurity.build();
	}

	 @Bean
	    public PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder();
	    }

	    @Bean
	    public AuthenticationManager authenticationManager(
	            AuthenticationConfiguration config) throws Exception {
	        return config.getAuthenticationManager();
	    }
}
