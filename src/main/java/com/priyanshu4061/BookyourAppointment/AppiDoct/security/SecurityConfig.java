//package com.priyanshu4061.BookyourAppointment.AppiDoct.security;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.http.HttpMethod;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.AuthenticationProvider;
//import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//public class SecurityConfig {
//
//    private final UserDetailsService userDetailsService;
//
//    public SecurityConfig(UserDetailsService userDetailsService) {
//        this.userDetailsService = userDetailsService;
//    }
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
//        httpSecurity.csrf(AbstractHttpConfigurer::disable)
//                .authorizeHttpRequests(request ->{
//                    request.requestMatchers(HttpMethod.GET, "/user").permitAll();
//                    request.anyRequest().authenticated();
//                })
//                .authenticationProvider(authenticationProvider())
//                .httpBasic(Customizer.withDefaults());
//        return httpSecurity.build();
//
//    }
//
//    @Bean
//    public PasswordEncoder passwordEncoder(){
//        return new BCryptPasswordEncoder() ;
//    }
//
////    @Bean
////    public UserDetailsService userDetailsService(){
////        UserDetails admin = User.builder()
////                .username("admin")
////                .password(passwordEncoder().encode("admin@1234"))
////                .roles("ADMIN")
////                .build();
////        UserDetails clinic = User.builder()
////                .username("clinic")
////                .password(passwordEncoder().encode("clinic@1234"))
////                .roles("CLINIC")
////                .build();
////        UserDetails guardian = User.builder()
////                .username("guardian")
////                .password(passwordEncoder().encode("guardian@1234"))
////                .roles("GUARDIAN")
////                .build();
////        return new InMemoryUserDetailsManager(admin,guardian,clinic);
////    }
//
//    @Bean
//    public AuthenticationProvider authenticationProvider(){
//        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
//        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
//        provider.setUserDetailsService(userDetailsService);
//        return provider;
//    }
//
//    @Bean
//    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
//        return configuration.getAuthenticationManager();
//    }
//}
