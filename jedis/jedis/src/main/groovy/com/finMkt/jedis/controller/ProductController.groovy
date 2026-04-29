package com.finMkt.jedis.controller

import com.finMkt.jedis.model.Product
import com.finMkt.jedis.service.ProductService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.cache.annotation.CachePut
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RestController
import java.util.*


@RestController
class ProductController {

    @Autowired
    ProductService productService

    @GetMapping("/allproducts")
    List<Product> getProducts()
    {
        return productService.getProducts()
    }

    @GetMapping("/{id}")
    Product getProduct(@PathVariable("id") String id)
    {
        print(id)
        return productService.getProduct(id)
    }

    @DeleteMapping("/{id}")
    String deleteProduct(@PathVariable("id") String id)
    {
        return productService.deleteProduct(id)
    }

    @PutMapping("/{id}")
    String updateProductName(@PathVariable("id") String id)
    {
        return productService.updateProductName(id);
    }

}
