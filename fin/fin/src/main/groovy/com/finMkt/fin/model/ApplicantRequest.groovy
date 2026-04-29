package com.finMkt.fin.model

import com.fasterxml.jackson.annotation.JsonFormat
import org.springframework.data.annotation.Id


class ApplicantRequest {

    @Id
    String id
    String loanid
    String type
    String firstName
    String lastName
    String email
    String mobile

    @JsonFormat(pattern = "yyyy-MM-dd")
    Date dateOfBirth

    Address address
    FinancialDetails financialDetails
    String occupation
}