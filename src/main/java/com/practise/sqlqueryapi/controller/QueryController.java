package com.practise.sqlqueryapi.controller;

import com.practise.sqlqueryapi.model.dto.ProductDTO;
import com.practise.sqlqueryapi.model.response.ProductResponse;
import com.practise.sqlqueryapi.service.QueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/query")
@RequiredArgsConstructor
public class QueryController {
    private final QueryService queryService;

    @GetMapping
    public List<ProductDTO> getQueryAndResult(){
        return queryService.getAllProducts();
    }

    @GetMapping("/res")
    public ProductResponse getProductsResponse(){
        return queryService.getProductResponse();
    }
}
