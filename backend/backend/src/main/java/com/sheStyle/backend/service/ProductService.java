package com.sheStyle.backend.service;

import java.util.List;
import java.util.Optional;

import com.sheStyle.backend.model.Product;
import com.sheStyle.backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    // GET ALL PRODUCTS
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    // SAVE PRODUCT
    public Product save(Product product){
        return repo.save(product);
    }

    // DELETE PRODUCT
    public void delete(String id){
        repo.deleteById(id);
    }

    // UPDATE BY CATEGORY
    public Product updateProductByCategory(String category, Product newProduct) {

        Optional<Product> existingProduct = repo.findByCategory(category);

        if (existingProduct.isPresent()) {
            Product product = existingProduct.get();

            // Replace fields
            product.setName(newProduct.getName());
            product.setPrice(newProduct.getPrice());
            product.setSizes(newProduct.getSizes());
            product.setColors(newProduct.getColors());
            product.setImageUrl(newProduct.getImageUrl());

            return repo.save(product); // save updated product
        } else {
            throw new RuntimeException("Product not found with category: " + category);
        }
    }

}