package vn.iostar.demo.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final UserDetailsService userDetailsService;

    @Bean
    PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }



    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(reg -> reg
                        .requestMatchers("/css/**","/js/**","/images/**","/webjars/**",
                                "/login","/register","/error").permitAll()
                        .requestMatchers("/admin/**").hasRole("ADMIN")         // khớp "ROLE_ADMIN"
                        .requestMatchers("/user/**").hasAnyRole("USER","ADMIN")
                        .anyRequest().authenticated()
                )
                .formLogin(f -> f
                        .loginPage("/login").permitAll()
                        .loginProcessingUrl("/login")
                        // Sau login, luôn đi qua /postLogin để tự quyết định trang đích
                        .defaultSuccessUrl("/postLogin", true)
                        .failureUrl("/login?error")
                )
                .logout(l -> l.logoutUrl("/logout").logoutSuccessUrl("/login?logout"))
        // Nếu form login của bạn CHƯA đính CSRF (hoặc bạn đã bọc th:if như mình chỉ),
        // có thể bật CSRF mặc định. Nếu còn lỗi CSRF, tạm mở dòng dưới:
         .csrf(csrf -> csrf.disable())
        ;
        return http.build();
    }
}
