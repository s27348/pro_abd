package com.example.inz.repository;

import com.example.inz.model.Product;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepository extends CrudRepository<Product, Integer> {
    boolean existsProductByName(String name);
}
