package com.practise.sqlqueryapi.model.response;

import com.practise.sqlqueryapi.model.dto.ProductDTO;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class ProductResponse {
    public String query;
    public int count;
    public List<ProductDTO> products;
}
