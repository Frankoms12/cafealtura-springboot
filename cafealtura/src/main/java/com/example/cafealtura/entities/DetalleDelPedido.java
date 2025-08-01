package com.example.cafealtura.entities;

import lombok.Data;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "detalle_del_pedido")
@Data
public class DetalleDelPedido {

    @Id
    private Integer id_detalle_pedido;

    @ManyToOne
    @JoinColumn(name = "id_pedido")
    private Pedido pedido;

    @ManyToOne
    @JoinColumn(name = "id_presentacion")
    private PresentacionDelProducto presentacionDelProducto;

    private Integer cantidad;
    private BigDecimal precio_unitario_venta;
    private BigDecimal subtotal;
}