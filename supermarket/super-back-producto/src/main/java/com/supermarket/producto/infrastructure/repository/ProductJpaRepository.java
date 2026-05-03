package com.supermarket.producto.infrastructure.repository;

import com.supermarket.producto.application.views.ProductSearchView;
import com.supermarket.producto.infrastructure.entity.ProductEntity;
import com.supermarket.producto.presentation.dto.ProductSearchResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductJpaRepository extends JpaRepository<ProductEntity,Long> {
    List<ProductEntity> findByName(String search);
    @Query(
            value = """
    SELECT
      p.id_producto AS productId,
      p.nombre AS productName,
      m.nombre AS brandName,
      ROUND((pp.costo_compra * 1.30) * (1 + p.impuesto_porcentaje / 100), 2) AS price
    FROM producto p
    JOIN marca m ON m.id_marca = p.id_marca
    JOIN producto_proveedor pp
      ON pp.id_producto = p.id_producto
     AND pp.proveedor_principal = 1
    WHERE p.activo = 1
      AND m.activo = 1
      AND p.nombre LIKE CONCAT(:query, '%')
    ORDER BY p.id_producto ASC
    """,
            countQuery = """
    SELECT COUNT(DISTINCT p.id_producto)
    FROM producto p
    JOIN marca m ON m.id_marca = p.id_marca
    JOIN producto_proveedor pp
      ON pp.id_producto = p.id_producto
     AND pp.proveedor_principal = 1
    WHERE p.activo = 1
      AND m.activo = 1
      AND p.nombre LIKE CONCAT(:query, '%')
    """,
            nativeQuery = true
    )
    Page<ProductSearchView> findAllProductsByName(@Param("query") String query, Pageable pageable);
}
