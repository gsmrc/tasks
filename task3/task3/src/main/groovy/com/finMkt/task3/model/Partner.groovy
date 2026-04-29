package com.finMkt.task3.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document


@Document(collection = "zipcodes")
class Partner {

    @Id
    String id;
    String partner;
    List<String> zipcodes;

}
