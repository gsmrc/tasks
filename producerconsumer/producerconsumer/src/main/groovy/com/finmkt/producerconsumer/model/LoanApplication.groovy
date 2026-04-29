package com.finmkt.producerconsumer.model

import groovy.transform.ToString
import org.springframework.data.annotation.Id

@ToString(includeNames = true)
class LoanApplication implements Serializable {

    @Id
    String loanid;
    String loanstatus;
    BigDecimal loanamount
    Boolean iscoapplicantavaliable
    String name
    int creditscore
}
