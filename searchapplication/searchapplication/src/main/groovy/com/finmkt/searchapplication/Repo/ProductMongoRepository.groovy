package com.finmkt.searchapplication.Repo

import com.finmkt.searchapplication.model.Product
import org.springframework.data.mongodb.repository.MongoRepository

public interface ProductMongoRepository extends MongoRepository<Product, String> { }