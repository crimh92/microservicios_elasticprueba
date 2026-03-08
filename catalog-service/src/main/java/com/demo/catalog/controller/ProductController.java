package com.demo.catalog.controller;

import com.demo.catalog.entity.ProductEntity;
import com.demo.catalog.service.ProductService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public ProductEntity create(@RequestBody ProductEntity product) {
        return service.create(product);
    }
}
