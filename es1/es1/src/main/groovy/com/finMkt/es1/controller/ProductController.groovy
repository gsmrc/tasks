package com.finMkt.es1.controller

import com.finMkt.es1.model.Product
import com.finMkt.es1.service.ProductService
import com.finMkt.es1.utils.ApiResponse
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatusCode
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController


@RestController
class ProductController {

    @Autowired
    ProductService productService

    @PostMapping("/products")
    public ResponseEntity<ApiResponse<?>> insert(@RequestBody Product product)
    {
        def response = productService.insert(product)
        return new ResponseEntity<ApiResponse<?>>(response, HttpStatusCode.valueOf(201));
    }


    @GetMapping("/allproducts")
    public ResponseEntity<ApiResponse<List<Product>>> getAllProducts()
    {
        def response = productService.getAllProducts()
        return new ResponseEntity<ApiResponse<List<Product>>>(response,HttpStatusCode.valueOf(200))
    }

    @GetMapping("/products/search")
    public ResponseEntity<ApiResponse<List<Product>>> searchByProductname(@RequestParam("keyword") String productname)
    {
        def response = productService.searchByProductname(productname)
        return new ResponseEntity<ApiResponse<List<Product>>>(response,HttpStatusCode.valueOf(200))
    }

    @GetMapping("/products/search/advanced")
    public ResponseEntity<ApiResponse<List<Product>>> advancedSearch(
            @RequestParam(name = "minPrice", required = false) Double minPrice,
            @RequestParam(name = "maxPrice", required = false) Double maxPrice,
            @RequestParam(name = "category", required = false) String category) {

        def response = productService.advancedSearch(minPrice, maxPrice, category)
        return new ResponseEntity<>(response, org.springframework.http.HttpStatus.OK)
    }

}
