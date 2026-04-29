package com.finMkt.es3.service

import com.finMkt.es3.Repo.ProductRepo
import com.finMkt.es3.model.Product
import com.finMkt.es3.util.GenericResponse
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service


@Service
class ProductService {

    @Autowired
    ProductRepo productRepo

     GenericResponse<?> create(Product product)
     {
         productRepo.save(product)
         return GenericResponse.success(201,"SUCCESS",[:])
     }

    GenericResponse<?> getAll()
    {
        List<Product> products = productRepo.findAll()
        return GenericResponse.success(200,"SUCCESS",products)
    }

    GenericResponse<?> searchByProductname(String name)
    {
        List<Product> products = productRepo.findByName(name);
        return GenericResponse.success(200,"SUCCESS",products)
    }
}
