package com.finMkt.es3.controller

import com.finMkt.es3.model.Product
import com.finMkt.es3.service.ProductService
import com.finMkt.es3.util.GenericResponse
import org.apache.hc.core5.http.protocol.ResponseServer
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatusCode
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController


@RestController
class ProductController {

    @Autowired
    ProductService productService

    @PostMapping("/create")
    public ResponseEntity<GenericResponse<?>> create(@RequestBody Product product)
    {
        def response = productService.create(product)
        return  new ResponseEntity<GenericResponse<?>>(response, HttpStatusCode.valueOf(201));
    }

    @GetMapping("/products")
    public ResponseEntity<GenericResponse<?>> getAll()
    {
        def response = productService.getAll()
        return new ResponseEntity<GenericResponse<?>>(response,HttpStatusCode.valueOf(200))
    }

    @GetMapping("/{name}")
    ResponseEntity<GenericResponse<?>>searchByProductname(@PathVariable("name")String name)
    {
        def response = productService.searchByProductname(name)
        return new ResponseEntity<GenericResponse<?>>(response,HttpStatusCode.valueOf(200))
    }
}
