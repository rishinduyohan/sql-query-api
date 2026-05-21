package com.practise.sqlqueryapi.service.impl;

import com.practise.sqlqueryapi.model.dto.ProductDTO;
import com.practise.sqlqueryapi.model.response.ProductResponse;
import com.practise.sqlqueryapi.repository.QueryRepository;
import com.practise.sqlqueryapi.service.QueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.lang.classfile.instruction.SwitchCase;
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
    public ProductResponse getProductRequest(String request) {
        List<ProductDTO> products =  nativeRepository.getProductRequest(genarateSqlQuery(request));
        return ProductResponse.builder()
                .query(nativeRepository.getQueryString())
                .count(products.size())
                .products(products)
                .build();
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

    private String genarateSqlQuery(String request){
        if (request!=null && !request.isEmpty()){
            if (request.contains("most popular")){
                return "where rating > 4";
            } else if (request.contains("less popular")) {
                return "where rating < 4";
            }
        }
        return "";
    }
}
