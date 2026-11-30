package com.dcolores.pos.service;

import com.dcolores.pos.entity.Usuario;
import com.dcolores.pos.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.dcolores.pos.config.*;

@Service
public class UsuarioDetailsService implements UserDetailsService {

    private final UsuarioRepository repo;

    public UsuarioDetailsService(UsuarioRepository repo) {
        this.repo = repo;
    }
    
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario u = repo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
        UserDetails _user =User.withUsername(u.getUsername())
                .password(u.getPassword())
                .roles(u.getRol())
                .build();
        
        String nombreVisible = (u.getNombre() != null && !u.getNombre().isBlank())
                ? u.getNombre() + " " + u.getApellido()
                : u.getUsername();
        
        return new UsuarioPrincipal(
        		u.getId_usuario(),
        		_user.getUsername(),
        		_user.getPassword(),
        		_user.isEnabled(),
        		_user.getAuthorities(),
                nombreVisible
        );
    }
    
}
