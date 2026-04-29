package com.finMkt.loanApplication.repo

import com.finMkt.loanApplication.model.Base
import org.springframework.data.mongodb.MongoTransactionOptionsResolver
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.stereotype.Repository

@Repository
interface BaseRepo extends MongoRepository<Base,String> {
}
