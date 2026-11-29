package com.dcolores.pos.config;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;


@ControllerAdvice
public class GlobalModelAdvice {
	

    @ModelAttribute("usuarioSesion")
    public String usuarioActual(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "Usuario";
        }
        Object principal = authentication.getPrincipal();
        if (principal instanceof UsuarioPrincipal up) {
            return up.getNombre();
        }
        return authentication.getName();
    }
}
