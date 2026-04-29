package com.example.pratice.service

import com.example.pratice.Product
import com.example.pratice.advice.InvalidDataException
import com.example.pratice.advice.ProductNotFoundException
import com.example.pratice.repo.ProductRepo
import com.example.pratice.utils.ApiResponse
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import org.springframework.web.bind.annotation.PatchMapping


@Service
class ProductServiceImpl implements ProductService{

    @Autowired
    ProductRepo repo;
    @Override
    ApiResponse<?> create(Product product) {

        if(product.productname.trim().equals("") || product.quantity.trim().equals(""))
        {
            return ApiResponse.error(400);
        }

            repo.save(product);
        return ApiResponse.success("Producted Created Successfully..!",201);

    }

    @Override
    ApiResponse<?> getProducts() {

        List<Product> productList = repo.findAll();
        return ApiResponse.success(productList,200);
    }

    @Override
    ApiResponse<?> updateProduct(Map<String, String> val,String name) {
            if(val.get("quantity").trim().equals(""))
            {
                throw new InvalidDataException("Data is not valid");
            }

        Product product1 = repo.findByProductname(name);
        product1.setQuantity(val.get("quantity"))
        return ApiResponse.success("Updation Successfully done",201);

    }


    @Override
    ApiResponse<?> deleteProduct(String name) {
        if(name.trim().equals(""))
        {
            throw new InvalidDataException("In valid data Exception")
        }

        Product product1 = repo.findByProductname(name)
        if(product1 == null)
        {
            throw new ProductNotFoundException("Product Not Found");
        }
        repo.deleteById(product1.id)
        return ApiResponse.success("Product deleted Successfully..!",201);
    }

}
