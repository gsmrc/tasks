package com.example.pratice

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document


@Document
class Product {

    @Id
    String id;
    String productname;
    String quantity;

}
