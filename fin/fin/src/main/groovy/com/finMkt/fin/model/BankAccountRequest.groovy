package com.finMkt.fin.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document
class BankAccountRequest {
    @Id
    String id
    String accountNumber
    String accountName
    String bankName
    String routingNumber
    String accountType
    String purpose
    Boolean isActive

    BankAddress bankAddress
}
