package com.substring.auth.auth_app_backend.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(AbstractHttpConfigurer::disable);
                http.authorizeHttpRequests(auth->auth
                        .requestMatchers("/api/v1/auth/**").permitAll()
                        .requestMatchers("/api/v1/auth/register").permitAll()
                         .requestMatchers("/api/**").authenticated()
                        .anyRequest().authenticated())
                        .httpBasic(Customizer.withDefaults());

        return http.build();


    }


    //use for password encoder

    @Bean
    public PasswordEncoder getPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }



//    @Bean
//    public UserDetailsService userDetailsService() {
//
//        User.UserBuilder usersBuilder = User.withDefaultPasswordEncoder();
//
//        UserDetails user1= usersBuilder.username("anjani").password("abc123").roles("ADMIN").build();
//        UserDetails user2= usersBuilder.username("kumar").password("abc1234").roles("ADMIN").build();
//        UserDetails user3= usersBuilder.username("singh").password("abc12345").roles("USER").build();
//
//
//        return new InMemoryUserDetailsManager(user1, user2, user3);
//
//    }



}
