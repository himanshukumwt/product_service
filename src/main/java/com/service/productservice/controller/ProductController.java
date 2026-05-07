package com.service.productservice.controller;

import com.service.productservice.entity.Model;
import com.service.productservice.response.ApiResponse;
import com.service.productservice.service.Productservice;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@AllArgsConstructor
public class ProductController {

    private final Productservice service;


    @PostMapping("/insertproduct")
    public ResponseEntity<ApiResponse<Model>> create(@RequestBody Model product) {
        Model saved = service.saveProduct(product);
        return ResponseEntity.ok(
                new ApiResponse<>(true, "Product created successfully", saved)
        );
    }


    @GetMapping("/getall")
    public ResponseEntity<ApiResponse<List<Model>>> getAll() {
        List<Model> list = service.getAllProducts();
        return ResponseEntity.ok(
                new ApiResponse<>(true, "Products fetched successfully", list)
        );
    }


    @GetMapping("get/{id}")
    public ResponseEntity<ApiResponse<?>> getById(@PathVariable String id) {
        Model product = service.getProductById(id);

        if (product != null) {
            return ResponseEntity.ok(
                    new ApiResponse<>(true, "Product found", product)
            );
        } else {
            return ResponseEntity.status(404).body(
                    new ApiResponse<>(false, "Product not found", null)
            );
        }
    }


    @PutMapping("update/{id}")
    public ResponseEntity<ApiResponse<?>> update(@PathVariable String id,
                                                 @RequestBody Model product) {

        Model updated = service.updateProduct(id, product);

        if (updated != null) {
            return ResponseEntity.ok(
                    new ApiResponse<>(true, "Product updated successfully", updated)
            );
        } else {
            return ResponseEntity.status(404).body(
                    new ApiResponse<>(false, "Product not found", null)
            );
        }
    }


    @DeleteMapping("delete/{id}")
    public ResponseEntity<ApiResponse<?>> delete(@PathVariable String id) {

        service.deleteProduct(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Product deleted successfully", null)
        );
    }
}
