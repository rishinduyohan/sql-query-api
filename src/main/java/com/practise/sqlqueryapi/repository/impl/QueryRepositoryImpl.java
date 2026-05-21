package com.practise.sqlqueryapi.repository.impl;

import com.practise.sqlqueryapi.model.dto.ProductDTO;
import com.practise.sqlqueryapi.model.entity.Product;
import com.practise.sqlqueryapi.repository.QueryRepository;
import com.practise.sqlqueryapi.repository.mapper.ProductRowMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class QueryRepositoryImpl implements QueryRepository {

    private final JdbcTemplate template;
    private String sql;

    @Override
    public List<Product> getALlProducts() {
        return template.query("SELECT * FROM products",
                new BeanPropertyRowMapper<>(Product.class));
    }

    @Override
    public List<ProductDTO> getProductResponse() {
        sql = "SELECT * FROM products";
        return template.query(sql,
                new ProductRowMapper());
    }

    @Override
    public List<ProductDTO> getProductRequest(String request) {
        sql = "SELECT * FROM products "+request;
        return template.query(sql,
                new ProductRowMapper());
    }

    @Override
    public String getQueryString() {
       return sql;
    }
}
