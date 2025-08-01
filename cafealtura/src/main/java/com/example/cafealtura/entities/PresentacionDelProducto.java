package com.example.cafealtura.entities;

import lombok.Data;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "presentacion_del_producto")
@Data
public class PresentacionDelProducto {

    @Id
    private Integer id_presentacion;

    private String sku;
    private String nombre_presentacion;
    private BigDecimal precio;
    private Integer cantidad_inventario;
    private Integer peso_gr;
    private String tipo_molenda;
    private Boolean activo;

    @ManyToOne
    @JoinColumn(name = "id_producto")
    private Producto producto;
}