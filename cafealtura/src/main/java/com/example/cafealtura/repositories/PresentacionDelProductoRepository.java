package com.example.cafealtura.repositories;

import com.example.cafealtura.entities.PresentacionDelProducto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PresentacionDelProductoRepository extends JpaRepository<PresentacionDelProducto, Integer> {
}