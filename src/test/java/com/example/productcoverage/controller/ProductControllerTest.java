package com.example.productcoverage.controller;

import com.example.productcoverage.model.Product;
import com.example.productcoverage.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ProductService productService;

    @Test
    void getAll_ReturnHttp200_JsonArray() throws Exception {
        when(productService.getAllProducts()).thenReturn(List.of(
                new Product(1L, "Laptop", 1500.0, 5),
                new Product(2L, "Mouse", 25.0, 30)
        ));

        mockMvc.perform(get("/api/products")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Laptop"));

        verify(productService).getAllProducts();
    }

    @Test
    void getById_Found_ReturnHttp200() throws Exception {
        when(productService.getProductById(1L))
                .thenReturn(new Product(1L, "Laptop", 1500.0, 5));

        mockMvc.perform(get("/api/products/1")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Laptop"));

        verify(productService).getProductById(1L);
    }

    @Test
    void getById_NotFound_ReturnHttp404() throws Exception {
        when(productService.getProductById(999L))
                .thenThrow(new RuntimeException("Product not found with id = 999"));

        mockMvc.perform(get("/api/products/999")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());

        verify(productService).getProductById(999L);
    }

    @Test
    void post_ReturnHttp201_BodyContainsId() throws Exception {
        Product request = new Product(null, "Keyboard", 40.0, 10);
        Product response = new Product(3L, "Keyboard", 40.0, 10);

        when(productService.addProduct(any(Product.class))).thenReturn(response);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(3))
                .andExpect(jsonPath("$.name").value("Keyboard"));

        verify(productService).addProduct(any(Product.class));
    }

    @Test
    void update_ReturnHttp200() throws Exception {
        Product request = new Product(null, "Updated Laptop", 1800.0, 3);
        Product response = new Product(1L, "Updated Laptop", 1800.0, 3);

        when(productService.updateProduct(eq(1L), any(Product.class))).thenReturn(response);

        mockMvc.perform(put("/api/products/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Updated Laptop"));

        verify(productService).updateProduct(eq(1L), any(Product.class));
    }

    @Test
    void update_NotFound_ReturnHttp404() throws Exception {
        Product request = new Product(null, "Not Found", 10.0, 1);

        when(productService.updateProduct(eq(999L), any(Product.class)))
                .thenThrow(new RuntimeException("Product not found with id = 999"));

        mockMvc.perform(put("/api/products/999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound());

        verify(productService).updateProduct(eq(999L), any(Product.class));
    }

    @Test
    void delete_ReturnHttp204_NoContent() throws Exception {
        doNothing().when(productService).deleteProduct(1L);

        mockMvc.perform(delete("/api/products/1"))
                .andExpect(status().isNoContent())
                .andExpect(content().string(""));

        verify(productService).deleteProduct(1L);
    }

    @Test
    void delete_NotFound_ReturnHttp404() throws Exception {
        doThrow(new RuntimeException("Product not found with id = 999"))
                .when(productService).deleteProduct(999L);

        mockMvc.perform(delete("/api/products/999"))
                .andExpect(status().isNotFound());

        verify(productService).deleteProduct(999L);
    }
}
