package com.utp.ImportaFacil.repository;

import com.utp.ImportaFacil.model.Carrito;
import com.utp.ImportaFacil.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CarritoRepository extends JpaRepository<Carrito, Long> {
    Optional<Carrito> findByUsuario(Usuario usuario);
}
