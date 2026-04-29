package com.finMkt.fin.model;

import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class BankAddress {
    String street1;
    String street2;
    String city;
    String state;
    String zipcode;
    String country;
}
