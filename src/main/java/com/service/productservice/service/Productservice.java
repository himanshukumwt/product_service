package com.service.productservice.service;

import com.service.productservice.entity.Model;

import java.util.List;

public interface Productservice {
    void deleteProduct(String id);

    Model saveProduct(Model product);

    List<Model> getAllProducts();

    Model getProductById(String id);

    Model updateProduct(String id, Model product);
}
