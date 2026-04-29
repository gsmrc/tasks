package com.finMkt.loanApplication.repo

import com.finMkt.loanApplication.model.LoanApplication
import org.springframework.data.mongodb.repository.MongoRepository

interface LoanApplicationRepo extends MongoRepository<LoanApplication,String>{
}