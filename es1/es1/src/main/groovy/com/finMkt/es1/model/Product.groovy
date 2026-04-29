package com.finMkt.es1.model

import org.springframework.data.annotation.Id
import org.springframework.data.elasticsearch.annotations.Document


@Document(indexName = "products")
class Product {

    @Id
    String id;
    String productname;
    String description;
    String category;
    Long price;
    int rating;
    Long quantity;
}
