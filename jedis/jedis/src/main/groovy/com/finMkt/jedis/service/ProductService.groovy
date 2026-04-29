package com.finMkt.jedis.service

import com.finMkt.jedis.Repo.ProductRepo
import com.finMkt.jedis.model.Product
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Value
import org.springframework.cache.annotation.CacheEvict
import org.springframework.cache.annotation.CachePut
import org.springframework.cache.annotation.Cacheable
import org.springframework.data.redis.core.RedisTemplate
import org.springframework.stereotype.Service

import java.util.function.Function


@Service
class ProductService {

    @Autowired
    RedisTemplate<String,String> redisTemplate;

    @Autowired
    ProductRepo productRepo

    @Cacheable(value = "products",key = "'allProducts'" , unless = "#result.isEmpty()")
    List<String> getProducts()
    {
        return productRepo.findAll();
    }

    @Cacheable(value = "products", key = "#root.args[0]" )
    Product getProduct(String id)
    {
        return productRepo.findById(id).get()
    }

    @CacheEvict(value = "products" , key = "#root.args[0]")
    String deleteProduct(String id)
    {
        productRepo.deleteById(id);
        return "Deleted Successfully"
    }

    @CachePut(value = "products" , key = "#root.args[0]")
    String updateProductName(String id)
    {
        //maunally setting the cache
        redisTemplate.opsForValue().set()

        Optional<Product> product = productRepo.findById(id)
        Product p = product.get()
        p.productname = "Google pixel"

        productRepo.save(p)

        return "Updated Successfully...!"
    }

    <T> String  excuete(Function<String,T> claimReslover)
    {

    }
}
