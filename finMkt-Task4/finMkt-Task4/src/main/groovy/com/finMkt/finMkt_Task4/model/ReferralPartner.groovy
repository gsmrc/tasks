package com.finMkt.finMkt_Task4.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.index.Indexed
import org.springframework.data.mongodb.core.mapping.Document


@Document
class ReferralPartner {
    @Id
    String id;
    String partner;
    Set<String> zipcodes;
}
