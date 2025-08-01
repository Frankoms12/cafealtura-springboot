
package com.example.cafealtura.entities;

import lombok.Data;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "categoria")
@Data
public class Categoria {

    @Id
    private Integer id_categoria;

    private String nombre_categoria;
    private String descripcion;
}