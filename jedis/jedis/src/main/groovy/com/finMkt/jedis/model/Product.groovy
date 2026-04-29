package com.finMkt.jedis.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document
class Product implements Serializable{
    @Id
    String id
    String productname
    String quantity
}
