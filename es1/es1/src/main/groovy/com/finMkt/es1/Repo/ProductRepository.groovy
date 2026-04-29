package com.finMkt.es1.Repo

import com.finMkt.es1.model.Product
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository


interface ProductRepository extends ElasticsearchRepository<Product,String>{
    List<Product> findByProductname(String productname)
}
