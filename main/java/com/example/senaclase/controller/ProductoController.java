package com.example.senaclase.controller;

import com.example.senaclase.models.Producto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.senaclase.repository.ProductoRepositorio;

import java.util.List;

// Controlador REST que gestiona las operaciones del módulo de productos.
// Responde a los requerimientos, Casos de Uso e Historias de Usuario del diseño.
@RestController
@RequestMapping("/api/producto")
public class ProductoController {

    @Autowired
    private ProductoRepositorio productoRepositorio;

    // Caso de Uso: Consultar catálogo de productos (Retorna la lista completa)
    @GetMapping
    public List<Producto> obtenerTodos() {
        return productoRepositorio.findAll();
    }

    // Historia de Usuario: "Como administrador deseo registrar nuevos productos"
    @PostMapping
    public Producto crearProducto(@RequestBody Producto producto){
        return productoRepositorio.save(producto);
    }

    // Historia de Usuario: "Como administrador deseo modificar los datos de un producto existente"
    @PutMapping("/{id}")
    public Producto actualizarProducto(@PathVariable Long id, @RequestBody Producto productoDetalles){
        // Valida si el producto existe antes de modificarlo
        Producto producto = productoRepositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado en el id: " +id));

        // Pasa los nuevos datos recibidos desde Postman a la entidad
        producto.setNombre(productoDetalles.getNombre());
        producto.setPrecio(productoDetalles.getPrecio());
        producto.setStock(productoDetalles.getStock());

        // Guarda los cambios en la base de datos H2
        return productoRepositorio.save(producto);
    }
    // Caso de Uso: Eliminar un producto del inventario por su ID
    @DeleteMapping("/{id}")
    public String eliminarProducto(@PathVariable Long id) {
        Producto producto = productoRepositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con el id: " + id));

        productoRepositorio.delete(producto);
        return "El producto con ID " + id + " fue eliminado correctamente.";
    }

}