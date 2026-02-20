package com.sheStyle.backend.repository;

import com.sheStyle.backend.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface ProductRepository extends MongoRepository<Product,String> {
    Optional<Product> findByCategory(String category);
}
