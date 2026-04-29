package com.finMkt.fin.Repo

import com.finMkt.fin.model.ApplicantRequest
import org.springframework.data.mongodb.repository.MongoRepository

interface ApplicantRequestRepo extends MongoRepository<ApplicantRequest,String>{
    ApplicantRequest findByLoanid(String loanid);

}