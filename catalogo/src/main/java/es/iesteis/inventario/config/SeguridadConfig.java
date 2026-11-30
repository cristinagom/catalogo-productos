package es.iesteis.inventario.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration(proxyBeanMethods = false)
public class SeguridadConfig {
    @Bean
    @Profile("!seguridad")
    SecurityFilterChain aula(HttpSecurity http) throws Exception {
        return http
            .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
            .csrf(csrf -> csrf.ignoringRequestMatchers("/api/productos", "/graphql"))
            .build();
    }

    @Bean
    @Profile("!seguridad")
    InMemoryUserDetailsManager usuariosAula() {
        return new InMemoryUserDetailsManager();
    }

    @Bean
    @Profile("seguridad")
    SecurityFilterChain seguridad(HttpSecurity http) throws Exception {
        return http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(HttpMethod.GET, "/productos/nuevo").hasRole("EDITOR")
                .requestMatchers(HttpMethod.POST, "/api/productos", "/productos").hasRole("EDITOR")
                .anyRequest().permitAll())
            .csrf(csrf -> csrf.ignoringRequestMatchers("/graphql"))
            .formLogin(Customizer.withDefaults())
            .build();
    }

    @Bean
    @Profile("seguridad")
    InMemoryUserDetailsManager editores(@Value("${CATALOGO_EDITOR_PASSWORD}") String password) {
        if (password.isBlank()) {
            throw new IllegalArgumentException("La contraseña del editor no puede estar vacía");
        }
        var codificador = PasswordEncoderFactories.createDelegatingPasswordEncoder();
        var editor = User.withUsername("editor")
            .password(codificador.encode(password))
            .roles("EDITOR")
            .build();
        return new InMemoryUserDetailsManager(editor);
    }
}
