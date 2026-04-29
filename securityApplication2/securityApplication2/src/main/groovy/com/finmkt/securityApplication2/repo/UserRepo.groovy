package com.finmkt.securityApplication2.repo

import com.finmkt.securityApplication2.model.User
import org.springframework.data.mongodb.repository.MongoRepository

interface UserRepo extends MongoRepository<User,String>{
}