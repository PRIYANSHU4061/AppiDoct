package com.priyanshu4061.BookyourAppointment.AppiDoct.security;

import com.priyanshu4061.BookyourAppointment.AppiDoct.utility.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class AppConfig {

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity, JwtAuthenticationFilter jwtAuthFilter) throws Exception {
        httpSecurity
                .csrf(AbstractHttpConfigurer::disable) // JWT doesn’t use CSRF tokens
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.POST, "/api/user/logIn", "/api/user/sign").permitAll()
                        .requestMatchers(HttpMethod.DELETE, "/api/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/clinic").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/doctor").hasRole("ADMIN, CLINIC")
                        .requestMatchers(HttpMethod.POST, "/api/appointment").hasRole("ADMIN, GUARDIAN")
                        .requestMatchers(HttpMethod.GET , "/api/**").permitAll()
                        .anyRequest().authenticated() // everything else needs JWT
                )
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)); // no sessions in JWT
        httpSecurity.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
        return httpSecurity.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception{
        return configuration.getAuthenticationManager();
    }


//    @Bean
//    public UserDetailsService userDetailsService(){
//        UserDetails admin = User.builder()
//                .username("admin")
//                .password(passwordEncoder().encode("admin"))
//                .roles("ADMIN")
//                .build();
//
//        UserDetails guardian = User.builder()
//                .username("guardian")
//                .password(passwordEncoder().encode("guardian"))
//                .roles("GUARDIAN")
//                .build();
//
//        UserDetails clinic = User.builder()
//                .username("clinic")
//                .password(passwordEncoder().encode("clinic"))
//                .roles("CLINIC")
//                .build();
//
//        return new InMemoryUserDetailsManager(admin,guardian,clinic);
//    }





}
