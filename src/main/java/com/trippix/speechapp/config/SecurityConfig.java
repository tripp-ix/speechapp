package com.trippix.speechapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth
                        // Allow static resources
                        .requestMatchers("/css/**", "/js/**", "/styles.css", "/audio/**").permitAll()

                        // Allow the H2 Console
                        .requestMatchers("/h2-console/**").permitAll()

                        // Access to public pages
                        .requestMatchers("/", "/speeches/**", "/audio/**").permitAll()

                        .requestMatchers("/admin/**").hasRole("ADMIN")

                        // Everything else needs authentication
                        .anyRequest().authenticated())

                // use standard login page
                .formLogin(Customizer.withDefaults())

                // bring the user back to the home page after logout
                .logout(logout -> logout
                        .logoutSuccessUrl("/")
                        .permitAll());

        http.csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**"));
        http.headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()));

        return http.build();
    }

    // Password encoder
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Users
    @Bean
    public UserDetailsService userDeatilsService(PasswordEncoder encoder) {

        String password = encoder.encode("SecurePassword123!");

        // login for the user
        UserDetails user = User.builder().username("user").password(password).roles("USER").build();

        // login for the admin
        UserDetails admin = User.builder()
                .username("admin").password(password).roles("ADMIN", "USER").build();

        return new InMemoryUserDetailsManager(user, admin);
    }
}
