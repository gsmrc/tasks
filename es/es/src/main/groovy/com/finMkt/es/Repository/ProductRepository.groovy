package com.finMkt.es.Repository

import com.finMkt.es.model.Product
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository
import org.springframework.stereotype.Repository


@Repository
interface ProductRepository extends ElasticsearchRepository<Product, String> {
    List<Product> findByNameContaining(String name)
    List<Product> findByCategory(String category)
}
