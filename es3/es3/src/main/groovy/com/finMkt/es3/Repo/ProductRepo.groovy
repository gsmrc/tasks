package com.finMkt.es3.Repo

import com.finMkt.es3.model.Product
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository

interface ProductRepo extends ElasticsearchRepository<Product,String> {


    List<Product> findByName(String name)

}
