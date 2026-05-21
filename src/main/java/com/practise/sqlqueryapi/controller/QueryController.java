package com.practise.sqlqueryapi.controller;

import com.practise.sqlqueryapi.model.response.ProductResponse;
import com.practise.sqlqueryapi.service.QueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/query")
@RequiredArgsConstructor
@CrossOrigin("*")
public class QueryController {
    private final QueryService queryService;

    @GetMapping
    public ProductResponse getProductsResponse(){
        return queryService.getProductResponse();
    }
    @GetMapping("/req")
    public ProductResponse getProductsRequest(@RequestBody String request){
        return queryService.getProductRequest(request);
    }
}
