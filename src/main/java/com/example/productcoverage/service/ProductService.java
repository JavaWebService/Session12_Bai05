package com.example.productcoverage.service;

import com.example.productcoverage.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1L);

    public ProductService() {
        products.add(new Product(nextId.getAndIncrement(), "Laptop", 1500.0, 5));
        products.add(new Product(nextId.getAndIncrement(), "Mouse", 25.0, 30));
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public Product getProductById(Long id) {
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product not found with id = " + id));
    }

    public Product addProduct(Product product) {
        product.setId(nextId.getAndIncrement());
        products.add(product);
        return product;
    }

    public Product updateProduct(Long id, Product updatedProduct) {
        Product existingProduct = getProductById(id);
        existingProduct.setName(updatedProduct.getName());
        existingProduct.setPrice(updatedProduct.getPrice());
        existingProduct.setQuantity(updatedProduct.getQuantity());
        return existingProduct;
    }

    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        products.remove(product);
    }
}
