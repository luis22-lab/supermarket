package com.supermarket.producto.infrastructure.mapper;

import com.supermarket.producto.domain.model.Product;
import com.supermarket.producto.domain.model.ProductBean;
import com.supermarket.producto.infrastructure.entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductInfraMapper {

    @Mapping(source = "idBrand",target = "brand.idBrand")
    @Mapping(target = "brand.products", ignore = true)
    ProductEntity toEntity(Product p);

    @Mapping(source = "brand.idBrand",target = "idBrand")
    ProductBean toBean(ProductEntity p);
}
