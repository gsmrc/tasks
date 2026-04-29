package com.finMkt.finMkt_Task4.model

import com.fasterxml.jackson.annotation.JsonProperty
import groovy.transform.Canonical
import groovy.transform.builder.Builder
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document


@Document
@Canonical
@Builder
public class Application {
    @Id
    String id;
     Long loanAmount;
     String loanPurpose;
     Long totalDebts;
     String referralPartner;
     Boolean isCoApplicantAvailable;
     String loanStatus;
     Set<String> targetedLenders;
     String publishedAt;
}
