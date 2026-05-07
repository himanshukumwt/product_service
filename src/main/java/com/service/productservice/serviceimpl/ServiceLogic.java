package com.service.productservice.serviceimpl;

import com.service.productservice.entity.Model;
import com.service.productservice.repository.ProductRepository;

import com.service.productservice.service.Productservice;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ServiceLogic implements Productservice {

    private final ProductRepository repo;

    public ServiceLogic(ProductRepository repo) {
        this.repo = repo;
    }


    @Override
    public Model saveProduct(Model product) {
        return repo.save(product);
    }


    @Override
    public List<Model> getAllProducts() {
        return repo.findAll();
    }


    @Override
    public Model getProductById(String id) {
        return repo.findById(id).orElse(null);
    }


    @Override
    public Model updateProduct(String id, Model product) {

        Model existing = repo.findById(id).orElse(null);

        if (existing != null) {
            existing.setProductsName(product.getProductsName());
            existing.setProductType(product.getProductType());
            existing.setUserId(product.getUserId());
            return repo.save(existing);
        }

        return null;
    }


    @Override
    public void deleteProduct(String id) {
        repo.deleteById(id);
    }
}
