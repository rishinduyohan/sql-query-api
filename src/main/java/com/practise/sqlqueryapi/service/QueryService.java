package com.practise.sqlqueryapi.service;

import com.practise.sqlqueryapi.model.dto.ProductDTO;
import com.practise.sqlqueryapi.model.entity.Product;
import com.practise.sqlqueryapi.model.response.ProductResponse;

import java.util.List;

public interface QueryService {
    List<ProductDTO> getAllProducts();

    ProductResponse getProductResponse();
}
