package com.supermarket.producto.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name="producto")
@Data
@Getter
@Setter
@NoArgsConstructor
public class ProductEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_producto")
    private Long idProduct;
    private String sku;
    @Column(name="nombre")
    private String name;
    @Column(name="id_categoria")
    private Long idCategory;
    @Column(name="unidad_medida")
    private String mediaUnit;
    @Column(name="impuesto_porcentaje")
    private BigDecimal imp;
    @Column(name="activo")
    private Boolean active;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="id_marca",nullable = false)
    private BrandEntity brand;
}
