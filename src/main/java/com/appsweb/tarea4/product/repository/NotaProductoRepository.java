package com.appsweb.tarea4.product.repository;

import com.appsweb.tarea4.product.NotaProducto;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface NotaProductoRepository extends JpaRepository<NotaProducto, Long> {
    @Query("SELECT AVG(n.nota) FROM NotaProducto n WHERE n.id_producto = :id_producto")
    Double findAverageNotaByProductoId(@Param("id_producto") Integer id_producto);
}
