package com.example.pratice.service

import com.example.pratice.Product
import com.example.pratice.utils.ApiResponse
import org.apache.coyote.Response
import org.springframework.http.ResponseEntity

interface ProductService {

    ApiResponse<?> create(Product product);
    ApiResponse<?> getProducts();
    ApiResponse<?> updateProduct(Map<String,String> val,String name);
    ApiResponse<?> deleteProduct(String name);

}