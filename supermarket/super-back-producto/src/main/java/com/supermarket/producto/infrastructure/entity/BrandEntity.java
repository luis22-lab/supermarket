package com.supermarket.producto.infrastructure.entity;

import com.supermarket.producto.domain.model.Product;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="marca")
@Data
@Getter
@Setter
@NoArgsConstructor
public class BrandEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_marca")
    private Long idBrand;
    @Column(name="nombre")
    private String name;
    @Column(name="activo")
    private Boolean active;
    @OneToMany(mappedBy = "brand")
    private Set<ProductEntity> products = new HashSet<>();
}
