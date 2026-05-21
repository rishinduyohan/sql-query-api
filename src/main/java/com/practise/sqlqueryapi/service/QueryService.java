package com.practise.sqlqueryapi.service;

import com.practise.sqlqueryapi.model.dto.ProductDTO;
import com.practise.sqlqueryapi.model.response.ProductResponse;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface QueryService {
    List<ProductDTO> getAllProducts();
    ProductResponse getProductRequest(@RequestBody String request);
    ProductResponse getProductResponse();
}
