package com.practise.sqlqueryapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/query")
public class QueryController {

    @GetMapping
    public String getQueryAndResult(){
        return "Sql Query Test";
    }
}
