package org.example.bai03_ss14;

import lombok.RequiredArgsConstructor;
import org.example.bai03_ss14.model.Product;
import org.example.bai03_ss14.repository.ProductRepository;
import org.example.bai03_ss14.service.FlashSaleService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@RequiredArgsConstructor
public class Bai03Ss14Application {

    public static void main(String[] args) {
        SpringApplication.run(Bai03Ss14Application.class, args);
    }

    @Bean
    CommandLineRunner run(ProductRepository productRepository, FlashSaleService flashSaleService) {
        return args -> {

            Product product = new Product("iPhone 15", 5);
            productRepository.save(product);

            for (int i = 1; i <= 10; i++) {
                new Thread(() -> {
                    flashSaleService.buyProduct(product.getId(), 1);
                }, "User-" + i).start();
            }

            Thread.sleep(5000);
        };
    }
}