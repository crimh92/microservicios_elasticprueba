package com.demo.search.controller;

import com.demo.search.document.ProductDocument;
import com.demo.search.repository.ProductSearchRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/search/products")
public class ProductSearchController {

    private final ProductSearchRepository repository;

    public ProductSearchController(ProductSearchRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<ProductDocument> search(@RequestParam String q) {
        return repository.findByNameContaining(q);
    }

    @GetMapping("/category/{category}")
    public List<ProductDocument> byCategory(@PathVariable String category) {
        return repository.findByCategory(category);
    }
}
