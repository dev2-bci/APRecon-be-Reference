package com.borneochemical.soa.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.borneochemical.soa.service.CustomUserDetailsService;

@Configuration
public class SecurityConfig {
	 @Autowired
	    private CustomUserDetailsService customUserDetailsService;
	    
	    @Bean
	    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	        http
	            .csrf(csrf -> csrf.disable())
	            .authorizeHttpRequests(auth -> auth
	                    // Permit your Angular static resources and any public endpoints:
	                    .requestMatchers(
	                        "/index.html", 
	                        "/", 
	                        "/static/**", 
	                        "/assets/**", 
	                        "/dist/**", 
	                        "/login",      // If your Angular route is /login
	                        "/api/public/**"
	                    ).permitAll()
	                    .anyRequest().authenticated()
	                )
	                // Disable or override the default form login:
//	                .formLogin(form -> form
//	                    .loginPage("/login")  // or some Angular route
//	                    .permitAll()
//	                )
	                // Or remove form login altogether if you plan to use token-based or custom
	                // .formLogin(Customizer.withDefaults()) // Remove or comment out if you do NOT want the default login
	                .httpBasic(Customizer.withDefaults());
	         //   .cors(Customizer.withDefaults())
//	            .authorizeHttpRequests(auth -> auth
//	                .requestMatchers("/login", "/public/**","/api/invoice/login","/api/invoice/upload","/api/customers","/api/invoice/history").permitAll()
//	                .anyRequest().authenticated()
//	            );
	         //   .httpBasic(Customizer.withDefaults())
	        //    .formLogin(Customizer.withDefaults());
	            
	        return http.build();
	    }

	    @Bean
	    public PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder();
	    }
	    
	    // Optional: configure an authentication provider using your custom user details service
	    @Bean
	    public DaoAuthenticationProvider authenticationProvider() {
	        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
	        authProvider.setUserDetailsService(customUserDetailsService);
	        authProvider.setPasswordEncoder(passwordEncoder());
	        return authProvider;
	    }
}

