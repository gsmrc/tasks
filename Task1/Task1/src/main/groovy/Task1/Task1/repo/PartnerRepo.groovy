package Task1.Task1.repo

import Task1.Task1.model.ReferalPartner
import org.springframework.data.mongodb.repository.MongoRepository

interface PartnerRepo extends MongoRepository<ReferalPartner,String>{

    ReferalPartner findByName(String name);
}
