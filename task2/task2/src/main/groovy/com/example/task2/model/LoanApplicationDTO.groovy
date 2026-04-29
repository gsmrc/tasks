package com.example.task2.model


import com.fasterxml.jackson.annotation.JsonProperty
import groovy.transform.Canonical
import groovy.transform.builder.Builder
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import org.yaml.snakeyaml.events.Event;

import java.util.List;

@Document
@Canonical
@Builder
public class LoanApplicationDTO {

    @Id
    public String id;
    public Long loanAmount;
    public String loanPurpose;
    public Long totalDebts;
    public String referralPartner;
    public Boolean isCoApplicantAvailable;
    public String loanStatus;
    public List<String> targetedLenders;
    public String publishedAt;

}