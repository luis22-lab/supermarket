package com.supermarket.producto.presentation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductSearchResponse {

    private Long idProduct;
    private String name;
    private String sku;
    private String nameBrand;
    private String mediaUnit;

}
