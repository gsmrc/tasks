package com.finMkt.es.model

import org.springframework.data.annotation.Id
import org.springframework.data.elasticsearch.annotations.Document


@Document(indexName = "user_index")
class User {
    @Id
    String id
    String name
    String email
}
