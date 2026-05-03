package com.supermarket.producto.domain.model;

import java.math.BigDecimal;

public interface Product {
    Long getIdProduct();
    String getSku();
    String getName();
    Long getIdCategory();
    Long getIdBrand();
    String getMediaUnit();
    BigDecimal getImp();
    Boolean getActive();
}
