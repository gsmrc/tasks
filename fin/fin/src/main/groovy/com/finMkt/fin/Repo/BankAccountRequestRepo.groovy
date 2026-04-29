package com.finMkt.fin.Repo

import com.finMkt.fin.model.BankAccountRequest
import org.springframework.data.mongodb.repository.MongoRepository

interface BankAccountRequestRepo  extends MongoRepository<BankAccountRequest,String>{

}