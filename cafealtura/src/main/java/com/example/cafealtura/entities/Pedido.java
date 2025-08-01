package com.example.cafealtura.entities;

import lombok.Data;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pedido")
@Data
public class Pedido {

    @Id
    private Integer id_pedido;

    private LocalDateTime fecha_pedido;
    private String estado_pedido;
    private BigDecimal total_pedido;

    @ManyToOne
    @JoinColumn(name = "id_cliente")
    private Cliente cliente;
}