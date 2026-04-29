package com.finMkt.finMkt_common.dto

import groovy.transform.Canonical
import groovy.transform.builder.Builder

@Canonical
@Builder
class ApplicationDto {

    public Long loanAmount;
    public String loanPurpose;
    public Long totalDebts;
    public String referralPartner;
    public Boolean isCoApplicantAvailable;
}
