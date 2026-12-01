package com.utp.ImportaFacil.service;

import com.utp.ImportaFacil.model.*;
import com.utp.ImportaFacil.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProdImportadorRepository prodImportadorRepository;
    private final CarritoService carritoService;

    public PedidoService(PedidoRepository pedidoRepository,
                         ProdImportadorRepository prodImportadorRepository,
                         CarritoService carritoService) {
        this.pedidoRepository = pedidoRepository;
        this.prodImportadorRepository = prodImportadorRepository;
        this.carritoService = carritoService;
    }

    @Transactional
    public Pedido procesarPago(Usuario usuario, String metodoPago, String direccionEnvio) {
        Carrito carrito = carritoService.obtenerOCrearCarrito(usuario);

        if (carrito.getDetalles().isEmpty()) {
            throw new RuntimeException("El carrito está vacío.");
        }

        BigDecimal total = carritoService.calcularTotal(carrito);
        Pedido pedido = new Pedido(usuario, total, metodoPago, direccionEnvio, "PAGADO");

        for (DetalleCarrito itemCarrito : carrito.getDetalles()) {
            ProdImportador prodImp = itemCarrito.getProdImportador();
            int cantidad = itemCarrito.getCantidad();

            if (prodImp.getStock() < cantidad) {
                throw new RuntimeException("Stock insuficiente para: " + prodImp.getProducto().getNombre());
            }

            // Descontar stock
            prodImp.setStock(prodImp.getStock() - cantidad);
            prodImportadorRepository.save(prodImp);

            // Congelar precio y crear detalle del pedido
            BigDecimal precioUnitario = prodImp.getPrecio();
            BigDecimal subtotal = precioUnitario.multiply(BigDecimal.valueOf(cantidad));

            DetallePedido detallePedido = new DetallePedido(pedido, prodImp, cantidad, precioUnitario, subtotal);
            pedido.getDetalles().add(detallePedido);
        }

        Pedido pedidoGuardado = pedidoRepository.save(pedido);
        carritoService.vaciarCarrito(carrito);

        return pedidoGuardado;
    }

    public List<Pedido> listarPedidosPorUsuario(Usuario usuario) {
        return pedidoRepository.findByUsuarioOrderByFechaPedidoDesc(usuario);
    }
}
