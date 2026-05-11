package com.example.fitnesstracker.config;

import com.example.fitnesstracker.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Основной фильтр безопасности Spring Security.
     * Здесь настраиваются правила доступа к страницам.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 1. Отключаем CSRF-защиту (чтобы формы отправлялись без токена)
                .csrf(csrf -> csrf.disable())

                // 2. Настройка прав доступа
                .authorizeHttpRequests(auth -> auth
                        // Разрешаем всем заходить на страницы входа, регистрации и статические файлы
                        .requestMatchers("/auth/**", "/css/**", "/js/**").permitAll()
                        // Все остальные запросы требуют аутентификации
                        .anyRequest().authenticated()
                )

                // 3. Настройка формы входа
                .formLogin(form -> form
                        // Где находится наша страница логина
                        .loginPage("/auth/login")
                        // URL, на который отправляются данные формы (Spring Security обработает сам)
                        .loginProcessingUrl("/login")
                        // Куда перенаправлять после успешного входа
                        .defaultSuccessUrl("/dashboard", true)
                )

                // 4. Настройка выхода
                .logout(logout -> logout
                        // После выхода перенаправляем на страницу входа
                        .logoutSuccessUrl("/auth/login")
                        // Разрешаем всем видеть страницу выхода (даже неавторизованным)
                        .permitAll()
                );

        return http.build();
    }

    /**
     * Кодировщик паролей — BCrypt.
     * Он нужен, чтобы пароли не хранились в открытом виде.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Сервис, который загружает пользователя из базы по имени.
     * Spring Security будет использовать его для проверки логина и пароля.
     */
    @Bean
    public UserDetailsService userDetailsService(UserRepository userRepository) {
        return username -> {
            // Ищем пользователя в базе
            var user = userRepository.findByUsername(username)
                    .orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден"));
            // Возвращаем объект UserDetails, с которым работает Spring Security
            return new org.springframework.security.core.userdetails.User(
                    user.getUsername(),
                    user.getPassword(),
                    // Роль нашего пользователя (пока одна для всех)
                    List.of(new SimpleGrantedAuthority("ROLE_USER"))
            );
        };
    }
}