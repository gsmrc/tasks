package com.finMkt.es3.model

import org.springframework.data.annotation.Id
import org.springframework.data.elasticsearch.annotations.Document


@Document(indexName = "product2")
class Product {

    @Id
    String id;
    String name;
    String quantity;

}
