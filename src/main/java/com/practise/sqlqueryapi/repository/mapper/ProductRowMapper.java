package com.practise.sqlqueryapi.repository.mapper;

import com.practise.sqlqueryapi.model.dto.ProductDTO;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductRowMapper implements RowMapper<ProductDTO> {

    @Override
    public ProductDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(rs.getLong("id"));
        productDTO.setCategory(rs.getString("category"));
        productDTO.setName(rs.getString("name"));
        productDTO.setDiscount(rs.getInt("discount"));
        productDTO.setPrice(rs.getDouble("price_value"));

        if (productDTO.getPrice() > 5000 ){
            productDTO.setHighValue(true);
        }
        if (rs.getInt("rating") >= 5){
            productDTO.setPopular(true);
        }
        return productDTO;
    }
}
