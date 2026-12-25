package com.ticktrade.ticktradebackend;

import com.ticktrade.ticktradebackend.product.Product;
import com.ticktrade.ticktradebackend.product.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.math.BigDecimal;

@SpringBootApplication
@EnableJpaAuditing
public class TickTradeBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(TickTradeBackendApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(ProductRepository productRepo) {
        return args -> {
            Product p1 = new Product("iPhone 17", "designed from the inside out to be the most powerful iPhone models ever made.", new BigDecimal(1199), 10);

            productRepo.save(p1);

            System.out.println("Products stored: " + productRepo.count());
        };
    }
}
