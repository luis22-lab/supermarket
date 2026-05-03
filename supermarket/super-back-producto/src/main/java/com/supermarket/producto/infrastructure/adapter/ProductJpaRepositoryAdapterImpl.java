package com.supermarket.producto.infrastructure.adapter;

import com.supermarket.producto.application.views.ProductSearchView;
import com.supermarket.producto.domain.model.Product;
import com.supermarket.producto.domain.repository.ProductRepository;
import com.supermarket.producto.infrastructure.mapper.ProductInfraMapper;
import com.supermarket.producto.infrastructure.repository.ProductJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ProductJpaRepositoryAdapterImpl implements ProductRepository {

    private final ProductJpaRepository productJpaRepository;
    private final ProductInfraMapper mapper;


    @Override
    public List<Product> getProductsByCategory(Long idCategory) {
        return List.of();
    }

    @Override
    public Optional<Product> getProduct(Long id) {
        return Optional.empty();
    }

    @Override
    public List<Product> getProductByBrand(Long brand) {
        return List.of();
    }

    @Override
    public List<Product> findProductByName(String searchName) {
        return productJpaRepository.findByName(searchName).stream().map(entity -> (Product) mapper.toBean(entity)).toList();
    }

    @Override
    public Page<ProductSearchView> findProductByNameView(String query, Pageable pag) {
        return productJpaRepository.findAllProductsByName(query,pag);
    }
}
