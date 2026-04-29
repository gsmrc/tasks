package com.finMkt.es.model

import org.springframework.data.annotation.Id
import org.springframework.data.elasticsearch.annotations.Document
import org.springframework.data.elasticsearch.annotations.Field
import org.springframework.data.elasticsearch.annotations.FieldType

@Document(indexName = "products")
class Product {
    @Id
    String id

    @Field(type = FieldType.Text, analyzer = "standard")
    String name

    @Field(type = FieldType.Text)
    String description

    @Field(type = FieldType.Keyword)
    String category

    @Field(type = FieldType.Double)
    Double price

    @Field(type = FieldType.Double)
    Double rating
}