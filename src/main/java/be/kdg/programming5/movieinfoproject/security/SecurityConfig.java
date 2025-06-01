package be.kdg.programming5.movieinfoproject.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import static org.springframework.security.web.util.matcher.AntPathRequestMatcher.antMatcher;
import static org.springframework.security.web.util.matcher.RegexRequestMatcher.regexMatcher;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

        return httpSecurity
                .authorizeHttpRequests(http ->
                        http.requestMatchers("/").permitAll()
                                .requestMatchers("/css/**", "/webjars/**", "/js/**" , "/signup").permitAll()
                                .requestMatchers(
                                        regexMatcher("/(movies-info|movies-info\\?id=\\d+)"),
                                        antMatcher("/actors"),
                                        antMatcher("/movies")
                                ).permitAll()
                                .requestMatchers("/actor/new", "/movie/new").authenticated()
                                .requestMatchers(HttpMethod.GET, "/api/movies-info").permitAll()
                                .requestMatchers(HttpMethod.GET, "/api/movies-info/*").permitAll()
                                .requestMatchers(HttpMethod.OPTIONS).permitAll()
                                .requestMatchers(HttpMethod.GET, "/api/directors-info/*").permitAll()
                                .requestMatchers(HttpMethod.PATCH, "/api/directors-info/*").permitAll() // For the separate client
                                .requestMatchers(HttpMethod.GET, "/api/actors-info").permitAll()
                                .anyRequest().authenticated())

                .formLogin(login -> login.loginPage("/login").permitAll()
                        .defaultSuccessUrl("/movies", true))
                .csrf(csrf -> csrf.ignoringRequestMatchers(
                        antMatcher(HttpMethod.PATCH, "/api/directors-info/*")
                ))
                .exceptionHandling(handling -> handling.authenticationEntryPoint(
                        (request, response, authException) -> {
                            if (request.getRequestURI().startsWith("/api")) {
                                if (authException instanceof InsufficientAuthenticationException) {
                                    response.setStatus(HttpStatus.UNAUTHORIZED.value());
                                } else {
                                    response.setStatus(HttpStatus.FORBIDDEN.value());
                                }
                            } else {
                                response.sendRedirect("/login");
                            }
                        }))
                .build();
    }

    @Bean
    BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                        .allowedOrigins("http://localhost:9000")
                        .allowedMethods(
                                HttpMethod.GET.name(), HttpMethod.PATCH.name());
            }
        };
    }


}
