package com.finmkt.producerconsumer.repo

import com.finmkt.producerconsumer.model.LoanApplication
import org.springframework.data.mongodb.repository.MongoRepository

interface LoanApplicationRepo extends MongoRepository<LoanApplication,String>{
}
