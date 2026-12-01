package com.utp.ImportaFacil.repository;

import com.utp.ImportaFacil.model.Pedido;
import com.utp.ImportaFacil.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByUsuarioOrderByFechaPedidoDesc(Usuario usuario);
}
