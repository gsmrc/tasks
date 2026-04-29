package com.example.Task1.model

import groovy.transform.Canonical
import groovy.transform.builder.Builder
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document


@Document
@Canonical
@Builder
class ReferalPartner {
    @Id
    String id;
    String partner;
    List<Long> zipcodes;
}
