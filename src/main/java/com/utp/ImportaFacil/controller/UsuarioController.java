package com.utp.ImportaFacil.controller;

import com.utp.ImportaFacil.model.Usuario;
import com.utp.ImportaFacil.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.security.Principal;
import java.util.Optional;

@Controller
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/login")
    public String login(Principal principal, Model model) {
        // Si principal != null, significa que Spring Security ya lo tiene autenticado
        if (principal != null) {
            return "redirect:/";
        }
        model.addAttribute("usuario", new Usuario());
        return "login"; 
    }

    @PostMapping("/registro")
    public String procesarRegistro(@Valid @ModelAttribute("usuario") Usuario usuario, 
                                   BindingResult result, Model model) {
        
        if (result.hasErrors()) {
            model.addAttribute("errorRegistro", "Por favor, corrija los errores en el formulario.");
            return "login";
        }

        Optional<Usuario> correoExistente = usuarioService.buscarPorCorreo(usuario.getCorreo());
        if (correoExistente.isPresent()) {
            model.addAttribute("errorRegistro", "El correo electrónico ya se encuentra registrado.");
            return "login";
        }

        // IMPORTANTE: Dentro de usuarioService.registrar(usuario) debes encriptar la clave
        usuarioService.registrar(usuario);
        
        // Redirigimos con ?registrado=true para que se active tu alerta verde del HTML
        return "redirect:/login?registrado=true";
    }
    
    @GetMapping("/registro/verificar-correo")
    @ResponseBody
    public boolean verificarCorreo(@RequestParam String correo) {
        return usuarioService.buscarPorCorreo(correo).isPresent();
    }
}
