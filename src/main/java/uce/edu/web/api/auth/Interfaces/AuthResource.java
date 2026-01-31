package uce.edu.web.api.auth.Interfaces;

import java.time.Instant;
import java.util.Set;

import io.smallrye.jwt.build.Jwt;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
public class AuthResource {

    public static class TokenResponse {
    
        public String accessToken;
        public long expiresAt;
        public String role;
        
        public TokenResponse() {

        }
        public TokenResponse(String accessToken, long expiresAt, String role) {
            this.accessToken = accessToken;
            this.expiresAt = expiresAt;
            this.role = role;
        }
    }
    
    @POST
    @Path("/token")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public TokenResponse token(
        @FormParam("user") String user,
        @FormParam("password") String password
    ) {
        boolean ok = true;
        String role = "admin";

        if (!ok) return null;

        String jwt = Jwt.issuer("matricula-auth")
                .subject(user)
                .groups(Set.of(role))
                .issuedAt(Instant.now())
                .expiresAt(Instant.now().plusSeconds(3600))
                .sign();

        return new TokenResponse(jwt, Instant.now().plusSeconds(3600).getEpochSecond(), role);
    }
}

