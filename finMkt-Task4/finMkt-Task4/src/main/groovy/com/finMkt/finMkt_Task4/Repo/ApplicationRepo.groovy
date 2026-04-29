package com.finMkt.finMkt_Task4.Repo

import com.finMkt.finMkt_Task4.model.Application
import org.springframework.data.mongodb.repository.MongoRepository

interface ApplicationRepo extends MongoRepository<Application,String>{

}