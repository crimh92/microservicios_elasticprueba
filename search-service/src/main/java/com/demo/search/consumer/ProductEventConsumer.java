package com.demo.search.consumer;

import com.demo.search.document.ProductDocument;
import com.demo.search.event.ProductEvent;
import com.demo.search.repository.ProductSearchRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ProductEventConsumer {

    private final ProductSearchRepository repository;

    public ProductEventConsumer(ProductSearchRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "product-events", groupId = "search-service")
    public void consume(ProductEvent event) {
        if ("PRODUCT_CREATED".equals(event.getEventType()) ||
            "PRODUCT_UPDATED".equals(event.getEventType())) {

            ProductDocument doc = new ProductDocument();
            doc.setProductId(event.getProductId());
            doc.setName(event.getName());
            doc.setDescription(event.getDescription());
            doc.setCategory(event.getCategory());
            doc.setBrand(event.getBrand());
            doc.setPrice(event.getPrice());
            doc.setAvailable(event.isAvailable());

            repository.save(doc);
        }

        if ("PRODUCT_DELETED".equals(event.getEventType())) {
            repository.deleteById(event.getProductId());
        }
    }
}
