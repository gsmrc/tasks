package com.finMkt.es.controller

import com.finMkt.es.Repository.ProductRepository
import com.finMkt.es.model.Product
import com.finMkt.es.service.ProductSearchService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/products")
class ProductController {

    @Autowired
    ProductRepository repository

    @Autowired
    ProductSearchService searchService

    @PostMapping
    def addProduct(@RequestBody Product product) {
        return repository.save(product)
    }


    @GetMapping("/search")
    def search(@RequestParam("keyword") String keyword) {
        return repository.findByNameContaining(keyword)
    }
    @GetMapping("/search/advanced")
    def advancedSearch(
            @RequestParam("keyword") String keyword,
            @RequestParam(value = "minPrice", defaultValue = "0") Double minPrice,
            @RequestParam(value = "maxPrice", defaultValue = "10000") Double maxPrice,
            @RequestParam("category") String category
    ) {
        def response = searchService.searchAdvanced(keyword, minPrice, maxPrice, category)
        return response.hits().hits().collect { it.source() }
    }
}