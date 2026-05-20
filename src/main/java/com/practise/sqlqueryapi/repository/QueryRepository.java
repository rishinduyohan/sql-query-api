package com.practise.sqlqueryapi.repository;

import com.practise.sqlqueryapi.model.dto.ProductDTO;
import com.practise.sqlqueryapi.model.entity.Product;
import com.practise.sqlqueryapi.model.response.ProductResponse;

import java.util.List;

public interface QueryRepository {
    List<Product> getALlProducts();

    List<Product> getProductResponse();
}
