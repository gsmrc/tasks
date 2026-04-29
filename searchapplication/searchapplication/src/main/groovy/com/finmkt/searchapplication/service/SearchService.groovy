package com.finmkt.searchapplication.service

import com.finmkt.searchapplication.Repo.ProductElasticRepository
import com.finmkt.searchapplication.Repo.ProductMongoRepository
import com.finmkt.searchapplication.model.Product
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
public class SearchService {
    @Autowired private ProductMongoRepository mongoRepo;
    @Autowired private ProductElasticRepository elasticRepo;

    public void save(Product product) {
        mongoRepo.save(product);
        elasticRepo.save(product);
    }

    public List<Product> fastSearch(String query) {
        return elasticRepo.findByNameContainingIgnoreCase(query);
    }
}