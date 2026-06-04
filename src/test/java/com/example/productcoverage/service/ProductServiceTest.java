package com.example.productcoverage.service;

import com.example.productcoverage.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class ProductServiceTest {

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService();
    }

    @Test
    void getAll_ReturnNonEmptyList() {
        List<Product> products = productService.getAllProducts();

        assertThat(products).isNotEmpty();
        assertThat(products).hasSize(2);
    }

    @Test
    void getById_Found() {
        Product product = productService.getProductById(1L);

        assertThat(product).isNotNull();
        assertThat(product.getId()).isEqualTo(1L);
        assertThat(product.getName()).isEqualTo("Laptop");
    }

    @Test
    void getById_NotFound_ThrowException() {
        assertThatThrownBy(() -> productService.getProductById(999L))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Product not found with id = 999");
    }

    @Test
    void addProduct_Success() {
        Product product = new Product(null, "Keyboard", 40.0, 10);

        Product createdProduct = productService.addProduct(product);

        assertThat(createdProduct.getId()).isNotNull();
        assertThat(createdProduct.getId()).isEqualTo(3L);
        assertThat(productService.getAllProducts()).hasSize(3);
    }

    @Test
    void updateProduct_Success() {
        Product updatedProduct = new Product(null, "Gaming Laptop", 2000.0, 2);

        Product result = productService.updateProduct(1L, updatedProduct);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Gaming Laptop");
        assertThat(result.getPrice()).isEqualTo(2000.0);
        assertThat(result.getQuantity()).isEqualTo(2);
    }

    @Test
    void deleteProduct_RemovesElement() {
        int originalSize = productService.getAllProducts().size();

        productService.deleteProduct(1L);

        assertThat(productService.getAllProducts()).hasSize(originalSize - 1);
        assertThatThrownBy(() -> productService.getProductById(1L))
                .isInstanceOf(RuntimeException.class);
    }
}
