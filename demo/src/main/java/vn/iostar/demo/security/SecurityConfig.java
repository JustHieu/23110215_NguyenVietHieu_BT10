package vn.iostar.demo.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import java.io.IOException;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final UserDetailsService userDetailsService;

    @Bean
    PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }

    @Bean
    AuthenticationManager authenticationManager() {
        var dao = new DaoAuthenticationProvider();
        dao.setUserDetailsService(userDetailsService);
        dao.setPasswordEncoder(passwordEncoder());
        return new ProviderManager(dao);
    }

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(reg -> reg
                        .requestMatchers("/css/**","/js/**","/images/**","/login","/register").permitAll()
                        .requestMatchers("/admin/**").hasRole("ADMIN")               // khớp "ROLE_ADMIN"
                        .requestMatchers("/user/**").hasAnyRole("USER","ADMIN")      // khớp "ROLE_USER"/"ROLE_ADMIN"
                        .anyRequest().authenticated()
                )
                .formLogin(f -> f
                        .loginPage("/login").permitAll()
                        .loginProcessingUrl("/login")
                        .successHandler(this::onAuthSuccess)     // redirect theo role
                        .failureUrl("/login?error")
                )
                .logout(l -> l.logoutUrl("/logout").logoutSuccessUrl("/login?logout"));
        // Nếu bạn đang test và không dùng CSRF ở form, tạm mở dòng dưới:
        // .csrf(csrf -> csrf.disable());

        return http.build();
    }

    private void onAuthSuccess(jakarta.servlet.http.HttpServletRequest req,
                               jakarta.servlet.http.HttpServletResponse res,
                               Authentication auth) throws IOException {
        boolean isAdmin = auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch("ROLE_ADMIN"::equals);   // so sánh CHÍNH XÁC
        res.sendRedirect(isAdmin ? "/admin/home" : "/user/home");
    }
}
