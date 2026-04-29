package com.finMkt.loanApplication.model;


import groovy.transform.Canonical;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Canonical
@Document(collection = "Base64Url")
public class Base {
    @Id
    String id;
    String url;
}
