package com.finMkt.loanApplication.model

import groovy.transform.Canonical
import groovy.transform.builder.Builder
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

import java.time.Instant


@Document
@Builder
@Canonical
class LoanApplication {

    @Id
    String id;
    BigDecimal loanAmount;
    String loanPurpose;
    BigDecimal totalDebts;
    String referralPartner;
    Boolean isCoApplicantAvailable;
    String loanStatus;
    List<String> targetedLenders;
    String dateOfPublish;
}
