package com.ProdCRUD_Handson.Config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfiguration {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        
        http
            // 1. Disable CSRF (Cross-Site Request Forgery) - required for REST APIs
            .csrf(csrf -> csrf.disable())
            
            // 2. DISABLE THE DEFAULT HTML LOGIN PAGE (This fixes your redirect issue!)
            .formLogin(form -> form.disable()) 
            .httpBasic(basic -> basic.disable())
            
            // 3. Configure endpoint access
            .authorizeHttpRequests(auth -> auth
                // For practice, allow everything temporarily so you can test your controllers:
                .requestMatchers("/**").permitAll() 
                
                // NOTE for later: Once you add JWT, change the above lines to:
                // .requestMatchers("/login").permitAll()
                // .anyRequest().authenticated()
            )
            
            // 4. Set session management to STATELESS (required for JWT later)
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            );

        return http.build();
    }
}