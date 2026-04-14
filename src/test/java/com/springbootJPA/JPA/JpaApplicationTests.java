package com.springbootJPA.JPA;

import com.springbootJPA.JPA.entities.ProductEntity;
import com.springbootJPA.JPA.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

@SpringBootTest
class JpaApplicationTests {

    @Autowired
    ProductRepository productRepository;

    @Test
    void contextLoads() {
    }

    @Test
    void findAll() {
        ProductEntity productEntity = ProductEntity.builder()
                .sku("wew").title("chocklete").price(BigDecimal.valueOf(123.23)).quantity(12)
                .build();
        ProductEntity savedEntity = productRepository.save(productEntity);
        List<ProductEntity> list = productRepository.findAll();
    }

}
