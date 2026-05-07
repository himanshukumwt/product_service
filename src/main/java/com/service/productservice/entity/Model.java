package com.service.productservice.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "products")
public class Model {

    @Id
    private String id;
    private String productsName;
    private int productType;
    private int userId;

}
