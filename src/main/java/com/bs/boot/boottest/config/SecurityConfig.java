package com.bs.boot.boottest.config;
import com.bs.boot.boottest.common.token.JwtTokenFilter;
import com.bs.boot.boottest.security.AuthentificationDBProvider;
import com.bs.boot.boottest.security.MyAccessDenied;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsUtils;

@Configuration
@RequiredArgsConstructor
@EnableWebSecurity
public class SecurityConfig {

    private final AuthentificationDBProvider dbProvider;
    private final JwtTokenFilter tokenFilter;

    @Bean
    BCryptPasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(web->web.disable())
                .formLogin(formLogin->{
                  formLogin
                          .loginProcessingUrl("/login.do")
                          .successForwardUrl("/success.do");
                })
                .logout(logout->{
                    logout.logoutUrl("/logout.do");
                })
                .authorizeHttpRequests(authorize->{
                    authorize
                            .requestMatchers(CorsUtils::isPreFlightRequest).permitAll()
                            .requestMatchers("/resources/**").permitAll()
                            .requestMatchers("/admin/**").hasAnyRole("ADMIN")
//                            .requestMatchers("/demos/").permitAll()
//                            .requestMatchers("/demos/**").permitAll()
                            .requestMatchers("/auth/login.do").permitAll()
                            .requestMatchers("/**").permitAll()
                            .anyRequest().authenticated();
                })
                .authenticationProvider(dbProvider)
                .exceptionHandling(handle->{
                    handle.accessDeniedHandler(new MyAccessDenied());
                })
                .addFilterBefore(tokenFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

}
