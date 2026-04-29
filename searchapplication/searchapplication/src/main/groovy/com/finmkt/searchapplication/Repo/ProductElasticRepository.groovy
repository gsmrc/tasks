package com.finmkt.searchapplication.Repo

import com.finmkt.searchapplication.model.Product
import org.springframework.data.elasticsearch.annotations.Query
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository

public interface ProductElasticRepository extends ElasticsearchRepository<Product, String> {
    List<Product> findByNameContainingIgnoreCase(String name);

    @Query("{\"fuzzy\": {\"name\": {\"value\": \"?0\", \"fuzziness\": \"AUTO\"}}}")
    List<Product> findByNameFuzzy(String name);

}