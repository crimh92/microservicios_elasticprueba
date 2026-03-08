package com.demo.catalog.service;

import com.demo.catalog.entity.ProductEntity;
import com.demo.catalog.event.ProductEvent;
import com.demo.catalog.repository.ProductRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository repository;
    private final KafkaTemplate<String, ProductEvent> kafkaTemplate;

    public ProductService(ProductRepository repository,
                          KafkaTemplate<String, ProductEvent> kafkaTemplate) {
        this.repository = repository;
        this.kafkaTemplate = kafkaTemplate;
    }

    public ProductEntity create(ProductEntity product) {
        ProductEntity saved = repository.save(product);

        ProductEvent event = new ProductEvent();
        event.setEventType("PRODUCT_CREATED");
        event.setProductId(saved.getId());
        event.setName(saved.getName());
        event.setDescription(saved.getDescription());
        event.setCategory(saved.getCategory());
        event.setBrand(saved.getBrand());
        event.setPrice(saved.getPrice());
        event.setAvailable(saved.isAvailable());

        kafkaTemplate.send("product-events", saved.getId(), event);
        return saved;
    }
}
