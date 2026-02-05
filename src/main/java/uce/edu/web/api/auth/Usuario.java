package uce.edu.web.api.auth;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuarios")
public class Usuario extends PanacheEntity {
    public String username;
    public String password;
    public String role;

    public static Usuario findByUsername(String username){
        return find("username", username).firstResult();
    }
}
