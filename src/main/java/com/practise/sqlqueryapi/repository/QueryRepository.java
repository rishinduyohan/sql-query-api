package com.practise.sqlqueryapi.repository;

import com.practise.sqlqueryapi.model.entity.Product;

import java.util.List;

public interface QueryRepository {
    List<Product> getALlProducts();

    List<Product> getProductResponse();
    String getQueryString();
}
