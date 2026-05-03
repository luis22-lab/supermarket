package com.supermarket.producto.application.usecase;

import com.supermarket.producto.application.views.ProductSearchView;
import com.supermarket.producto.domain.model.Product;
import com.supermarket.producto.domain.repository.ProductRepository;
import com.supermarket.producto.domain.usecase.SearchProductUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class GetProductUseCaseImpl implements SearchProductUseCase {

    private final ProductRepository productRepository;

    @Override
    public Optional<List<Product>> getProductsByCategory(Long idCategory) {
        return Optional.empty();
    }

    @Override
    public Optional<Product> getProduct(Long id) {
        return Optional.empty();
    }

    @Override
    public Optional<List<Product>> getProductByBrand(Long brand) {
        return Optional.empty();
    }

    @Override
    public Page<ProductSearchView> findProductByNameView(String nameProduct, Pageable pag) {
        long start = System.nanoTime();

        Page<ProductSearchView> resultado = productRepository.findProductByNameView(nameProduct, pag);

        long elapsedMs = (System.nanoTime() - start) / 1_000_000;
        log.info("Busqueda productos query='{}' page={} size={} took={} ms",
                nameProduct, pag.getPageNumber(), pag.getPageSize(), elapsedMs);

        return resultado;
    }

}
