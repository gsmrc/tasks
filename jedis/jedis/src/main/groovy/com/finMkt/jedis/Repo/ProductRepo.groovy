package com.finMkt.jedis.Repo

import com.finMkt.jedis.model.Product
import org.springframework.data.mongodb.repository.MongoRepository

interface ProductRepo extends MongoRepository<Product,String> {
}
