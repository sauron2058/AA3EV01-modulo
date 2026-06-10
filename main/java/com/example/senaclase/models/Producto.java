package com.example.senaclase.models;

import jakarta.persistence.*;

//Entidad que repesenta la tabla "Producto" en la base de datos H2.
//Mapea los atributos definidos previamente en el diagrama de clases
//y responde a los requerimientos de almacenamiento del modulo.

@Entity
@Table (name= "Producto")

public class Producto {

    //Identificador unico autoincremental para cada producto
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Atributos del producto que corresponden a las especificaciones del diseño
    @Column
    private String nombre;

    @Column
    private double precio;

    @Column
    private int stock;

    //  Métodos Getters y Setters para el acceso y modificación de datos

    public Long getId() {
        return id;
    }

    public void setId(Long id) {this.id = id;}

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}


