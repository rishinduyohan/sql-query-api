package com.practise.sqlqueryapi.repository;

import com.practise.sqlqueryapi.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
