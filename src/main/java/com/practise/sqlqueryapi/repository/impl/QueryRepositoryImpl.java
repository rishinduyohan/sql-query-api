package com.practise.sqlqueryapi.repository.impl;

import com.practise.sqlqueryapi.model.dto.ProductDTO;
import com.practise.sqlqueryapi.model.entity.Product;
import com.practise.sqlqueryapi.model.response.ProductResponse;
import com.practise.sqlqueryapi.repository.QueryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class QueryRepositoryImpl implements QueryRepository {

    private final JdbcTemplate template;

    @Override
    public List<Product> getALlProducts() {
        return template.query("SELECT * FROM products",
                new BeanPropertyRowMapper<>(Product.class));
    }

    @Override
    public List<Product> getProductResponse() {
        return template.query("SELECT * FROM products",
                new BeanPropertyRowMapper<>(Product.class));
    }
}
