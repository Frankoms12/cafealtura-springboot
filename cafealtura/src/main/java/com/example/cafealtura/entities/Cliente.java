package com.example.cafealtura.entities;

import lombok.Data;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "cliente")
@Data
public class Cliente {

    @Id
    private Integer id_cliente;

    private String nombre;
    private String apellido;
    private String correo_electronico;
    private String telefono;
    private String direccion_envio_calle;
    private String direccion_envio_ciudad;
    private String direccion_envio_departamento;
    private String direccion_envio_codigo_postal;
    private LocalDateTime fecha_registro;
}