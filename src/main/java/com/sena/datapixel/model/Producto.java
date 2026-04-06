package com.sena.datapixel.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "productos")
@Data
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String codigoBarras; // El que lee el robot

    private String nombre;
    private Double precio;
    private Integer stockActual;
    private Integer stockMinimo;
}