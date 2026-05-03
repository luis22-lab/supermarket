package com.supermarket.producto.domain.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public  class ProductBean implements Product {
    
    private Long idProduct;
    private String sku;
    private String name;
    private Long idCategory;
    private Long idBrand;
    private String mediaUnit;
    private BigDecimal imp;
    private Boolean active;
}
