package com.supermarket.producto.application.views;

import java.math.BigDecimal;

public interface ProductSearchView {
    Long getProductId();
    String getProductName();
    String getBrandName();
    BigDecimal getPrice();
}
