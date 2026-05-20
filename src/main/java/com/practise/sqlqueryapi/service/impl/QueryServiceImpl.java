package com.practise.sqlqueryapi.service.impl;

import com.practise.sqlqueryapi.model.dto.ProductDTO;
import com.practise.sqlqueryapi.model.response.ProductResponse;
import com.practise.sqlqueryapi.repository.QueryRepository;
import com.practise.sqlqueryapi.service.QueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QueryServiceImpl implements QueryService {
    private final QueryRepository nativeRepository;


    @Override
    public List<ProductDTO> getAllProducts() {
        return nativeRepository.getALlProducts().stream()
                .map(product -> new ProductDTO(
                        product.getId(),
                        product.getName(),
                        product.getPriceValue(),
                        product.getCategory(),
                        product.getDiscount(),
                        product.getRating()>5,
                        product.getPriceValue()>5000
                )).toList();
    }

    @Override
    public ProductResponse getProductResponse() {
        List<ProductDTO> products =  nativeRepository.getProductResponse();
        return ProductResponse.builder()
                .query(nativeRepository.getQueryString())
                .count(products.size())
                .products(products)
                .build();
    }
}
