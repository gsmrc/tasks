package com.finmkt.searchapplication.model

import groovy.transform.Canonical
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document


@Canonical
@Document(collection = "products")
@org.springframework.data.elasticsearch.annotations.Document(indexName = "products")
public class Product {
    @Id
    private String id;
    private String name;
    private String description;
    private double price;
}