package com.supermarket.producto.presentation.bean;

import com.supermarket.producto.application.views.ProductSearchView;
import com.supermarket.producto.domain.usecase.SearchProductUseCase;
import com.supermarket.producto.presentation.mapper.ProductPresMapper;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.joinfaces.viewscope.ViewScope;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.context.annotation.Scope;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;

@Component("searchProductBean")
@Scope(value = ViewScope.SCOPE_VIEW, proxyMode = ScopedProxyMode.TARGET_CLASS)
@RequiredArgsConstructor
@Getter
@Setter
public class SearchProductBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private final SearchProductUseCase searchProductUseCase ;
    private final ProductPresMapper mapper;
    private List<ProductSearchView> lista;
    private int page = 0;
    private int size = 10;
    private long totalElements;
    private int totalPages;
    private String searchName;
    private String appliedQuery;
    private static final Logger log = LoggerFactory.getLogger(SearchProductBean.class);

    public void search(){
        String q = (searchName == null) ? "" : searchName.trim();
        if(q.isBlank()){
            lista = Collections.emptyList();
            page = 0;
            totalElements = 0;
            totalPages  = 0;
            appliedQuery = null;
            return;
        }
        page = 0;
        appliedQuery = q;
        loadPage(appliedQuery);
    }

    public void nextPage() {
        if (appliedQuery != null && page + 1 < totalPages) {
            page++;
            loadPage(appliedQuery);
        }
    }
    public void prevPage() {
        if (appliedQuery != null && page > 0) {
            page--;
            loadPage(appliedQuery);
        }
    }

    public void clear(){
        this.searchName = null;
        this.appliedQuery = null;
        lista = Collections.emptyList();
        page = 0;
        totalElements = 0;
        totalPages = 0;
    }

    private void loadPage(String query) {
        Page<ProductSearchView> result = searchProductUseCase.findProductByNameView(query, PageRequest.of(page, size));
        lista = result.getContent();
        totalElements = result.getTotalElements();
        totalPages = result.getTotalPages();
    }
}