package com.example.task2.repo

import com.example.task2.model.LoanApplicationDTO
import org.springframework.data.mongodb.repository.MongoRepository

interface LoanApplicationDtoRepo extends MongoRepository<LoanApplicationDTO,String>{

}