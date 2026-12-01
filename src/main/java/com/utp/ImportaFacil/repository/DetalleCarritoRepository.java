package com.utp.ImportaFacil.repository;

import com.utp.ImportaFacil.model.Carrito;
import com.utp.ImportaFacil.model.DetalleCarrito;
import com.utp.ImportaFacil.model.ProdImportador;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface DetalleCarritoRepository extends JpaRepository<DetalleCarrito, Long> {
    Optional<DetalleCarrito> findByCarritoAndProdImportador(Carrito carrito, ProdImportador prodImportador);
}
