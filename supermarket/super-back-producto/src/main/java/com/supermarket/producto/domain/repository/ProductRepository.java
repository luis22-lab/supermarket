package com.supermarket.producto.domain.repository;

import com.supermarket.producto.application.views.ProductSearchView;
import com.supermarket.producto.domain.model.Product;
import com.supermarket.producto.presentation.dto.ProductSearchResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    List<Product> getProductsByCategory(Long idCategory);
    Optional<Product> getProduct(Long id);
    List<Product> getProductByBrand(Long brand);
    List<Product> findProductByName(String searchName);
    Page<ProductSearchView> findProductByNameView(String query, Pageable pag);
}
