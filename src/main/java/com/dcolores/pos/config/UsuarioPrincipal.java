package com.dcolores.pos.config;

import java.util.Collection;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

public class UsuarioPrincipal extends User {
	private final String nombre;
	private final Long id;

    public UsuarioPrincipal(
    		Long id,
    		String username,
                            String password,
                            boolean enabled,
                            Collection<? extends GrantedAuthority> authorities,
                            String nombre) {
        super(username, password, enabled, true, true, true, authorities);
        this.id= id;
        this.nombre = nombre;
    }
    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }
}
