package com.supermarket.producto.presentation.mapper;

import com.supermarket.producto.domain.model.Product;
import com.supermarket.producto.domain.model.ProductBean;
import com.supermarket.producto.presentation.dto.ProductSearchRequest;
import com.supermarket.producto.presentation.dto.ProductSearchResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductPresMapper {

    ProductBean toBean(ProductSearchRequest p);
}
