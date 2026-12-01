package com.utp.ImportaFacil.controller;

import com.utp.ImportaFacil.model.Carrito;
import com.utp.ImportaFacil.model.Usuario;
import com.utp.ImportaFacil.service.CarritoService;
import com.utp.ImportaFacil.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequestMapping("/carrito")
public class CarritoController {

    private final CarritoService carritoService;
    private final UsuarioService usuarioService;

    public CarritoController(CarritoService carritoService, UsuarioService usuarioService) {
        this.carritoService = carritoService;
        this.usuarioService = usuarioService;
    }

    // Método auxiliar para obtener el Usuario autenticado desde MySQL
    private Usuario obtenerUsuarioAutenticado(Principal principal) {
        return usuarioService.buscarPorCorreo(principal.getName())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    @GetMapping
    public String verCarrito(Principal principal, Model model) {
        Usuario usuario = obtenerUsuarioAutenticado(principal);

        Carrito carrito = carritoService.obtenerOCrearCarrito(usuario);
        model.addAttribute("paginaActual", "carrito");
        model.addAttribute("carrito", carrito);
        model.addAttribute("total", carritoService.calcularTotal(carrito));

        return "carrito";
    }

    @PostMapping("/agregar")
    public String agregarAlCarrito(@RequestParam Long idProdImportador,
                                   @RequestParam(defaultValue = "1") int cantidad,
                                   Principal principal,
                                   RedirectAttributes redirectAttributes) {
        Usuario usuario = obtenerUsuarioAutenticado(principal);

        try {
            carritoService.agregarProducto(usuario, idProdImportador, cantidad);
            redirectAttributes.addFlashAttribute("mensajeExito", "Producto agregado al carrito.");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("mensajeError", e.getMessage());
        }

        return "redirect:/carrito";
    }

    @PostMapping("/eliminar/{idDetalle}")
    public String eliminarDelCarrito(@PathVariable Long idDetalle,
                                     RedirectAttributes redirectAttributes) {
        // Spring Security ya garantizó que el usuario está autenticado
        carritoService.eliminarDetalle(idDetalle);
        redirectAttributes.addFlashAttribute("mensajeExito", "Producto eliminado del carrito.");
        return "redirect:/carrito";
    }
}
