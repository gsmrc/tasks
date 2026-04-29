package com.example.task2.repo

import com.example.task2.model.LoanApplication
import org.springframework.data.mongodb.repository.MongoRepository

interface LoanApplicationRepo extends MongoRepository<LoanApplication,String>{

}