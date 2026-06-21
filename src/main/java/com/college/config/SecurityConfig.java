package com.college.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/", "/home", "/about", "/courses", "/faculty", "/admissions", "/admissions/apply",
                                "/contact", "/notices", "/noticeboard", "/gallery", "/events", "/event",
                                "/placements", "/placementcell", "/results", "/result", "/login", "/admin/login",
                                "/index.html", "/home.html", "/about.html", "/courses.html", "/faculty.html",
                                "/admission.html", "/admissions.html", "/contact.html", "/notices.html",
                                "/noticeboard.html", "/gallery.html", "/event.html", "/events.html",
                                "/placementcell.html", "/placements.html", "/result.html", "/results.html",
                                "/css/**", "/images/**", "/uploads/**", "/favicon.ico", "/error", "/error/**",
                                "/access-denied")
                        .permitAll()
                        .requestMatchers(HttpMethod.POST, "/contact/send", "/admissions/save").permitAll()
                        .requestMatchers("/admin/**", "/students/**", "/teachers/**", "/courses-admin/**").hasRole("ADMIN")
                        .requestMatchers("/faculty/**").hasRole("FACULTY")
                        .requestMatchers("/student/**").hasRole("STUDENT")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .defaultSuccessUrl("/admin/dashboard", true)
                        .failureUrl("/login?error")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                )
                .exceptionHandling(exception -> exception.accessDeniedPage("/access-denied"));

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
