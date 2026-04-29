package com.example.pratice.controller

import com.example.pratice.Product
import com.example.pratice.advice.ProductNotFoundException
import com.example.pratice.service.ProductService
import com.example.pratice.utils.ApiResponse
import com.example.pratice.utils.CreateResponseEntity
import org.apache.coyote.Response
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController


@RestController
class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("/product")
    public ResponseEntity<ApiResponse<?>> products()
    {
        throw new ProductNotFoundException("Products not found..!");
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<?>> create(@RequestBody Product product)
    {
        ApiResponse<?> response = productService.create(product);

        return CreateResponseEntity.create(response);
    }

    @GetMapping("/all/products")
    public ResponseEntity<ApiResponse<?>> allProducts()
    {
        ApiResponse<?> response = productService.getProducts();

        return CreateResponseEntity.create(response);
    }

    @PutMapping("/update/quantity/{productname}")
    public ResponseEntity<ApiResponse<?>> updateProduct(@RequestBody Map<String,String> updatedvalue,@PathVariable("productname")String name)
    {
        ApiResponse<?> response = productService.updateProduct(updatedvalue,name);
        return CreateResponseEntity.create(response);

    }

    @DeleteMapping("/delete/{productname}")
    public ResponseEntity<ApiResponse<?>> deleteProduct(@PathVariable("productname") String name)
    {
        ApiResponse<?> response = productService.deleteProduct(name);
        return CreateResponseEntity.create(response);
    }
}
