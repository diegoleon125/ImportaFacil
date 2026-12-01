package com.utp.ImportaFacil.service;

import com.utp.ImportaFacil.model.*;
import com.utp.ImportaFacil.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class CarritoService {

    private final CarritoRepository carritoRepository;
    private final DetalleCarritoRepository detalleCarritoRepository;
    private final ProdImportadorRepository prodImportadorRepository;

    public CarritoService(CarritoRepository carritoRepository,
                          DetalleCarritoRepository detalleCarritoRepository,
                          ProdImportadorRepository prodImportadorRepository) {
        this.carritoRepository = carritoRepository;
        this.detalleCarritoRepository = detalleCarritoRepository;
        this.prodImportadorRepository = prodImportadorRepository;
    }

    public Carrito obtenerOCrearCarrito(Usuario usuario) {
        return carritoRepository.findByUsuario(usuario)
                .orElseGet(() -> carritoRepository.save(new Carrito(usuario)));
    }

    @Transactional
    public void agregarProducto(Usuario usuario, Long idProdImportador, int cantidad) {
        ProdImportador prodImp = prodImportadorRepository.findById(idProdImportador)
                .orElseThrow(() -> new RuntimeException("Producto de importador no encontrado."));

        if (prodImp.getStock() < cantidad) {
            throw new RuntimeException("Stock insuficiente.");
        }

        Carrito carrito = obtenerOCrearCarrito(usuario);
        Optional<DetalleCarrito> detalleExistente = detalleCarritoRepository
                .findByCarritoAndProdImportador(carrito, prodImp);

        if (detalleExistente.isPresent()) {
            DetalleCarrito detalle = detalleExistente.get();
            int nuevaCantidad = detalle.getCantidad() + cantidad;
            if (prodImp.getStock() < nuevaCantidad) {
                throw new RuntimeException("No hay suficiente stock para agregar más unidades.");
            }
            detalle.setCantidad(nuevaCantidad);
            detalleCarritoRepository.save(detalle);
        } else {
            DetalleCarrito nuevoDetalle = new DetalleCarrito(carrito, prodImp, cantidad);
            carrito.getDetalles().add(nuevoDetalle);
            detalleCarritoRepository.save(nuevoDetalle);
        }
    }

    @Transactional
    public void eliminarDetalle(Long idDetalle) {
        detalleCarritoRepository.deleteById(idDetalle);
    }

    public BigDecimal calcularTotal(Carrito carrito) {
        BigDecimal total = BigDecimal.ZERO;
        for (DetalleCarrito item : carrito.getDetalles()) {
            BigDecimal precio = item.getProdImportador().getPrecio();
            BigDecimal subtotal = precio.multiply(BigDecimal.valueOf(item.getCantidad()));
            total = total.add(subtotal);
        }
        return total;
    }

    @Transactional
    public void vaciarCarrito(Carrito carrito) {
        carrito.getDetalles().clear();
        carritoRepository.save(carrito);
    }
}
