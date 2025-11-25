package com.company.ciudadela.config;

import static org.springframework.security.config.Customizer.withDefaults;

import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusReactiveJwtDecoder;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.oauth2.server.resource.authentication.ReactiveJwtAuthenticationConverterAdapter;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

  @Value("${app.security.jwt.secret:change-me-super-secret}")
  private String jwtSecret;

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  public SecurityWebFilterChain securityFilterChain(ServerHttpSecurity http) {
    var jwtAuthConverter = new JwtAuthenticationConverter();
    var gac = new JwtGrantedAuthoritiesConverter();
    gac.setAuthoritiesClaimName("roles");
    gac.setAuthorityPrefix("ROLE_");
    jwtAuthConverter.setJwtGrantedAuthoritiesConverter(gac);
    var reactiveJwtConverter = new ReactiveJwtAuthenticationConverterAdapter(jwtAuthConverter);
    return http.csrf(ServerHttpSecurity.CsrfSpec::disable)
        .cors(withDefaults())
        .authorizeExchange(
            auth ->
                auth.pathMatchers(HttpMethod.POST, "/api/auth/login")
                    .permitAll()
                    .pathMatchers(HttpMethod.GET, "/api/orders/report", "/api/orders/end-date")
                    .hasAnyRole("ADMIN", "EMPLOYER", "CLIENT")
                    .pathMatchers(HttpMethod.GET, "/api/inventory")
                    .hasAnyRole("ADMIN", "EMPLOYER")
                    .pathMatchers(HttpMethod.POST, "/api/orders")
                    .hasAnyRole("ADMIN")
                    .pathMatchers("/api/**")
                    .authenticated()
                    .anyExchange()
                    .permitAll())
        .oauth2ResourceServer(
            oauth -> oauth.jwt(jwt -> jwt.jwtAuthenticationConverter(reactiveJwtConverter)))
        .build();
  }

  @Bean
  public JwtDecoder jwtDecoder() {
    SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    return NimbusJwtDecoder.withSecretKey(key).build();
  }

  @Bean
  public ReactiveJwtDecoder reactiveJwtDecoder() {
    SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    return NimbusReactiveJwtDecoder.withSecretKey(key).build();
  }
}
