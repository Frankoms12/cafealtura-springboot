package com.example.cafealtura.repositories;

import com.example.cafealtura.entities.DetalleDelPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleDelPedidoRepository extends JpaRepository<DetalleDelPedido, Integer> {

}