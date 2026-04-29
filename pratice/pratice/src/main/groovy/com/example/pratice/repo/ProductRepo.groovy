package com.example.pratice.repo

import com.example.pratice.Product
import org.springframework.data.mongodb.repository.MongoRepository

interface ProductRepo extends MongoRepository<Product,String>{

    Product findByProductname(String name);
}
