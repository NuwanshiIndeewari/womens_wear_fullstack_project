package com.sheStyle.backend.controller;

import com.sheStyle.backend.model.Product;
import com.sheStyle.backend.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @GetMapping
    public List<Product> getAll(){
        return service.getAllProducts();
    }

    @PostMapping
    public Product add(@RequestBody Product p){
        return service.save(p);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id){
        service.delete(id);
        return ("successfully deleted");
    }
    @PutMapping("/{category}")
    public Product update(@PathVariable String category, @RequestBody Product p){
        return service.updateProductByCategory(category, p);

    }
}
