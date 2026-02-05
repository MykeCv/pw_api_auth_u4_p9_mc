package uce.edu.web.api.auth.Interfaces;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/autorizacion")
public class AuthResource {

    @Inject
    AuthService authService;

    @GET
    @Path("/token")
    @Produces(MediaType.APPLICATION_JSON)
    public TokenResponse token(
            @QueryParam("username") String username,
            @QueryParam("password") String password) {
        return authService.authenticate(username, password);
    }
}


/*@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
public class AuthResource {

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
      public static class TokenResponse {
    
        public String accessToken;
        public long expiresAt;
        public String role;
        
        public TokenResponse(String accessToken, long expiresAt, String role) {
            this.accessToken = accessToken;
            this.expiresAt = expiresAt;
            this.role = role;
        }
    }
    
}
 

/*@Path("/autorizacion")
public class AuthResource {
 
    /*@GET
    @Path("/token")
    @Produces(MediaType.APPLICATION_JSON)
    public TokenResponse token(
            @QueryParam("user") String user,
            @QueryParam("password") String password

    ) {
 
        boolean ok = true;
        String role = "admin";
        if (ok) {
 
        String issuer = "matricula-auth";
        long ttl = 3600;
 
        Instant now = Instant.now();
        Instant exp = now.plusSeconds(ttl);
 
        String jwt = Jwt.issuer(issuer)
                .subject(user)
                .groups(Set.of(role))    
                .issuedAt(now)
                .expiresAt(exp)
                .sign();
 
        return new TokenResponse(jwt, exp.getEpochSecond(), role);
        }
        else{
            return null;
        }
    }
 
        public static class TokenResponse {
        public String accessToken;
        public long expiresAt;
        public String role;
 
        public TokenResponse() {}
        public TokenResponse(String accessToken, long expiresAt, String role) {
            this.accessToken = accessToken;
            this.expiresAt = expiresAt;
            this.role = role;
        }
    }*/



