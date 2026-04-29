package com.finMkt.finMkt_Task4.Repo

import com.finMkt.finMkt_Task4.model.ReferralPartner
import org.springframework.data.mongodb.repository.MongoRepository

interface LoanApplicationRepo extends MongoRepository<ReferralPartner,String>{

    boolean existsByPartner(String name );

    ReferralPartner findByPartner(String partner);



}
