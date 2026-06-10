package com.example.senaclase.repository;

import com.example.senaclase.models.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

// Repositorio encargado de la comunicación directa con la base de datos H2.
// Hereda los métodos CRUD estándar (guardar, buscar, actualizar, eliminar) de JpaRepository.
public interface ProductoRepositorio extends JpaRepository<Producto, Long> {
}
