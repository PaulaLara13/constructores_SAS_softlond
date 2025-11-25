package com.company.ciudadela.api;

import com.company.ciudadela.api.dto.LoginRequest;
import com.company.ciudadela.api.dto.LoginResponse;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import jakarta.validation.Valid;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.stream.Collectors;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;
import com.company.ciudadela.repository.reactive.UserReactiveRepository;
import io.jsonwebtoken.security.Keys;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserReactiveRepository userRepo;
    private final PasswordEncoder encoder;

    public AuthController(UserReactiveRepository userRepo, PasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.encoder = encoder;
    }

    @Value("${app.security.jwt.secret:change-me-super-secret}")
    private String jwtSecret;

    @Value("${app.security.jwt.ttlSeconds:3600}")
    private long ttlSeconds;

    @PostMapping("/login")
    public Mono<ResponseEntity<LoginResponse>> login(@Valid @RequestBody LoginRequest req) {
        return userRepo.findById(req.getUsername())
                .flatMap(user -> {
                    boolean ok = encoder.matches(req.getPassword(), user.getPassword());
                    if (!ok) return Mono.empty();
                    var roles = java.util.Arrays.stream(user.getRoles().split(","))
                            .map(String::trim)
                            .filter(s -> !s.isEmpty())
                            .collect(Collectors.toList());
                    var now = Instant.now();
                    return Mono.fromCallable(() -> {
                                SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
                                var token = Jwts.builder()
                                        .setSubject(user.getUsername())
                                        .claim("roles", roles)
                                        .setIssuedAt(Date.from(now))
                                        .setExpiration(Date.from(now.plusSeconds(ttlSeconds)))
                                        .signWith(key, SignatureAlgorithm.HS256)
                                        .compact();
                                return ResponseEntity.ok(new LoginResponse(token, ttlSeconds, user.getUsername(), roles));
                            })
                            .subscribeOn(Schedulers.boundedElastic());
                })
                .switchIfEmpty(Mono.just(ResponseEntity.status(401).build()));
    }
}
