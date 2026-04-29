package com.finmkt.searchapplication.controller

import com.finmkt.searchapplication.model.Product
import com.finmkt.searchapplication.service.SearchService
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private SearchService searchService;

    @PostMapping("/add")
    public String addProduct(@RequestBody Product product) {
        searchService.save(product);
        return "Product saved to MongoDB and indexed in Elasticsearch!";
    }

    @GetMapping("/search")
    public List<Product> searchProducts(@RequestParam String name) {
        return searchService.fastSearch(name);
    }
}