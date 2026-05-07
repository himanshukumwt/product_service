 package com.service.productservice.repository;

import com.service.productservice.entity.Model;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface ProductRepository extends MongoRepository<Model,String> {
}

