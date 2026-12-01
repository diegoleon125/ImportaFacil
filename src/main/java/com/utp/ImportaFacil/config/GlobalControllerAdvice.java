package com.utp.ImportaFacil.config;

import com.utp.ImportaFacil.model.Usuario;
import com.utp.ImportaFacil.repository.UsuarioRepository;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.security.Principal;

@ControllerAdvice
public class GlobalControllerAdvice {

    private final UsuarioRepository usuarioRepository;

    public GlobalControllerAdvice(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @ModelAttribute("usuarioLogueado")
    public Usuario agregarUsuarioAlModelo(Principal principal) {
        if (principal != null) {
            return usuarioRepository.findByCorreo(principal.getName()).orElse(null);
        }
        return null;
    }
}
