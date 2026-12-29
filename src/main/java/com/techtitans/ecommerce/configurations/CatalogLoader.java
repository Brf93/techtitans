package com.techtitans.ecommerce.configurations;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.techtitans.ecommerce.enums.ProductType;
import com.techtitans.ecommerce.models.Product;
import com.techtitans.ecommerce.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/** Loads the sample catalog from data/products.json when there are no products. */
@Component
public class CatalogLoader implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final ObjectMapper objectMapper;

    public CatalogLoader(ProductRepository productRepository, ObjectMapper objectMapper) {
        this.productRepository = productRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public void run(String... args) throws IOException {
        if (productRepository.count() > 0) {
            return;
        }
        List<Product> products = new ArrayList<>();
        try (InputStream json = new ClassPathResource("data/products.json").getInputStream()) {
            for (JsonNode item : objectMapper.readTree(json)) {
                List<String> images = new ArrayList<>();
                item.get("images").forEach(image -> images.add(image.asText()));
                products.add(new Product(
                        item.get("name").asText(),
                        item.get("price").asDouble(),
                        item.get("code").asText(),
                        item.get("description").asText(),
                        item.get("stock").asInt(),
                        item.get("brand").asText(),
                        new HashSet<>(List.of(item.get("category").asText())),
                        ProductType.valueOf(item.get("type").asText()),
                        images));
            }
        }
        productRepository.saveAll(products);
    }
}
