package com.finMkt.task3.repo

import com.finMkt.task3.model.Partner
import org.springframework.data.mongodb.repository.MongoRepository

interface PartnerRepo extends MongoRepository<Partner,String> {
    Optional<Partner> findByPartner(String referralPartnerName);
}
