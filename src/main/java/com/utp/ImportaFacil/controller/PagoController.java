package com.utp.ImportaFacil.controller;

import com.utp.ImportaFacil.model.Carrito;
import com.utp.ImportaFacil.model.Pedido;
import com.utp.ImportaFacil.model.Usuario;
import com.utp.ImportaFacil.service.CarritoService;
import com.utp.ImportaFacil.service.PedidoService;
import com.utp.ImportaFacil.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequestMapping("/pagos")
public class PagoController {

    private final CarritoService carritoService;
    private final PedidoService pedidoService;
    private final UsuarioService usuarioService;

    public PagoController(CarritoService carritoService,
                          PedidoService pedidoService,
                          UsuarioService usuarioService) {
        this.carritoService = carritoService;
        this.pedidoService = pedidoService;
        this.usuarioService = usuarioService;
    }

    private Usuario obtenerUsuarioAutenticado(Principal principal) {
        return usuarioService.buscarPorCorreo(principal.getName())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    @GetMapping
    public String mostrarFormularioPago(Principal principal, Model model, RedirectAttributes redirectAttributes) {
        Usuario usuario = obtenerUsuarioAutenticado(principal);

        Carrito carrito = carritoService.obtenerOCrearCarrito(usuario);
        if (carrito.getDetalles().isEmpty()) {
            redirectAttributes.addFlashAttribute("mensajeError", "Tu carrito está vacío.");
            return "redirect:/carrito";
        }

        model.addAttribute("paginaActual", "pagos");
        model.addAttribute("carrito", carrito);
        model.addAttribute("total", carritoService.calcularTotal(carrito));

        return "pagos";
    }

    @PostMapping("/procesar")
    public String procesarPago(@RequestParam String metodoPago,
                               @RequestParam String direccionEnvio,
                               Principal principal,
                               RedirectAttributes redirectAttributes) {
        Usuario usuario = obtenerUsuarioAutenticado(principal);

        try {
            Pedido pedido = pedidoService.procesarPago(usuario, metodoPago, direccionEnvio);
            redirectAttributes.addFlashAttribute("mensajeExito", "¡Pago realizado con éxito! Pedido #" + pedido.getId());
            return "redirect:/pagos/mis-pedidos";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("mensajeError", e.getMessage());
            return "redirect:/pagos";
        }
    }

    @GetMapping("/mis-pedidos")
    public String verMisPedidos(Principal principal, Model model) {
        Usuario usuario = obtenerUsuarioAutenticado(principal);

        model.addAttribute("paginaActual", "mis-pedidos");
        model.addAttribute("pedidos", pedidoService.listarPedidosPorUsuario(usuario));

        return "mis-pedidos";
    }
}
