package com.finMkt.es1.service

import com.finMkt.es1.Repo.ProductRepository
import com.finMkt.es1.model.Product
import com.finMkt.es1.utils.ApiResponse
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.data.elasticsearch.core.ElasticsearchOperations
import org.springframework.data.elasticsearch.core.query.Criteria
import org.springframework.data.elasticsearch.core.query.CriteriaQuery
import org.springframework.stereotype.Service
import org.springframework.data.elasticsearch.client.elc.NativeQuery


@Service
class ProductService {

    @Autowired
    ProductRepository productRepository

    @Autowired
    ElasticsearchOperations elasticsearchOperations

    ApiResponse<String> insert(Product product) {
        productRepository.save(product)
        return ApiResponse.success(201, "SUCCESS", [:])
    }

    ApiResponse<List<Product>> getAllProducts() {
        List<Product> productList = productRepository.findAll()
        return ApiResponse.success(200, "SUCCESS", productList)
    }

    ApiResponse<List<Product>> searchByProductname(String productname) {
        List<Product> productList = productRepository.findByProductname(productname)
        return ApiResponse.success(200, "SUCCESS", productList)
    }


    ApiResponse<List<Product>> advancedSearch(Double minPrice, Double maxPrice, String category) {
        Criteria criteria = new Criteria()
        if (category) {
            criteria = criteria.and("category").is(category)
        }
        if (minPrice != null) {
            criteria = criteria.and("price").greaterThanEqual(minPrice)
        }
        if (maxPrice != null) {
            criteria = criteria.and("price").lessThanEqual(maxPrice)
        }
        def query = new CriteriaQuery(criteria)
        def searchHits = elasticsearchOperations.search(query, Product.class)
        List<Product> products = searchHits.get().map { it.content }.toList()
        return ApiResponse.success(200, "SUCCESS", products)
    }

}
