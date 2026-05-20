package com.practise.sqlqueryapi.service.impl;

import com.practise.sqlqueryapi.model.dto.ProductDTO;
import com.practise.sqlqueryapi.model.entity.Product;
import com.practise.sqlqueryapi.model.response.ProductResponse;
import com.practise.sqlqueryapi.repository.ProductRepository;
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
                        product.getDiscount()
                )).toList();
    }

    @Override
    public ProductResponse getProductResponse() {
        List<Product> products =  nativeRepository.getProductResponse();
        ProductResponse productResponse = new ProductResponse();
        productResponse.setQuery(nativeRepository.getQueryString());
        productResponse.setCount(products.size());
        productResponse.setProducts(getAllProducts());
        return productResponse;
    }
}
