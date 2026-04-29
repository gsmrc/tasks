package com.example.Task1.repo

import com.example.Task1.model.ReferalPartner
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.stereotype.Repository


@Repository
interface PartnerRepo extends MongoRepository<ReferalPartner,String> {
    ReferalPartner findByPartner(String name);
}
