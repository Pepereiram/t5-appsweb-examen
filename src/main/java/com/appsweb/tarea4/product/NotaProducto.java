package com.appsweb.tarea4.product;

import jakarta.persistence.*;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
@Table(name = "nota_producto")
public class NotaProducto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_producto", nullable = false)
    private Integer id_producto;

    @Column(name = "nota", nullable = false)
    private Integer nota;

    public NotaProducto() {
    }

    public NotaProducto(Long id, Integer id_producto, Integer nota) {
        this.id = id;
        this.id_producto = id_producto;
        this.nota = nota;
    }

    // Getters

    public Long getId() {
        return id;
    }

    public Integer getId_producto() {
        return id_producto;
    }

    public Integer getNota() {
        return nota;
    }

    // Setters

    public void setId(Long id) {
        this.id = id;
    }

    public void setId_producto(Integer id_producto) {
        this.id_producto = id_producto;
    }

    public void setNota(Integer nota) {
        this.nota = nota;
    }
}
