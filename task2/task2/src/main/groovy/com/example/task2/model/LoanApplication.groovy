package com.example.task2.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document


@Document
class LoanApplication {
    @Id
    String id;
    Long  loanamount;
    String loanpurpose;
    Long total;
    String referralpartner;
    Boolean isCoapplicantAvaliable;

    List<String> targetedLenders = []
    String loanstatus = "PRIMARY_APPLICATION_IN_PROGRESS"
}
