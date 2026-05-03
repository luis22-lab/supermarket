package com.supermarket.producto.domain.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class BrandBean {
    private Long idBrand;
    private String name;
    private Boolean active;
}
