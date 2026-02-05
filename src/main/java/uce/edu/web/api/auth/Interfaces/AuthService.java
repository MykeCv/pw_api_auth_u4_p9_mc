package uce.edu.web.api.auth.Interfaces;

import java.time.Instant;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.web.api.auth.Usuario;

@ApplicationScoped
public class AuthService {

    @ConfigProperty(name = "auth.issuer")
    String issuer;

    public TokenResponse authenticate(String username, String password) {
        Usuario user = Usuario.findByUsername(username);

        if (user != null && user.password.equals(password)) {
            Set<String> groups = new HashSet<>(Arrays.asList(user.role.split(",")));
            long ttl = 10800;
            Instant now = Instant.now();
            Instant exp = now.plusSeconds(ttl);

            String jwt = Jwt.issuer(issuer)
                    .subject(username)
                    .groups(groups)
                    .issuedAt(now)
                    .expiresAt(exp)
                    .sign();

            return new TokenResponse(jwt, exp.getEpochSecond(), user.role);
        }
        return null;
    }
}

