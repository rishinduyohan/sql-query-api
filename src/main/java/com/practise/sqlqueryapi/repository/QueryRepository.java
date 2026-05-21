package com.practise.sqlqueryapi.repository;

import com.practise.sqlqueryapi.model.dto.ProductDTO;
import com.practise.sqlqueryapi.model.entity.Product;

import java.util.List;

public interface QueryRepository {
    List<Product> getALlProducts();
    List<ProductDTO> getProductResponse();
    List<ProductDTO> getProductRequest(String request);
    String getQueryString();
}
