package com.huertohogar.carrito.carrito.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "CARRITO")
public class Carrito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCarrito;

    @Column(name = "fecha_creacion", nullable = false)
    private Date fechaCreacuionCarrito;

    @Column(name = "fecha_actualizacion", nullable = false)
    private Date fechaActualizacionCarrito;

    @Column(name = "descuento", nullable = false)
    private String descuentoCarrito;

    @Column(name = "total", nullable = false)
    private Integer totalCarrito;

}
