package com.supermarket.producto.domain.usecase;

import com.supermarket.producto.application.views.ProductSearchView;
import com.supermarket.producto.domain.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface SearchProductUseCase {
    Optional<List<Product>> getProductsByCategory(Long idCategory);
    Optional<Product> getProduct(Long id);
    Optional<List<Product>> getProductByBrand(Long brand);
    Page<ProductSearchView> findProductByNameView(String nameProduct, Pageable pag);
}
