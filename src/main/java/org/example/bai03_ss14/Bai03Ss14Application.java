package org.example.bai03_ss14;

import lombok.RequiredArgsConstructor;
import org.example.bai03_ss14.model.Product;
import org.example.bai03_ss14.service.OrderService;
import org.example.bai03_ss14.service.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
public class Bai03Ss14Application {

    private final ProductService productService;

    public static void main(String[] args) {
        SpringApplication.run(Bai03Ss14Application.class, args);
    }

    @Bean
    CommandLineRunner initData() {
        return args -> {
            productService.save(new Product("Laptop", 10));
            productService.save(new Product("Phone", 5));
        };
    }

    @Bean
    CommandLineRunner testConcurrency(OrderService service) {
        return args -> {

            Runnable task = () -> {
                String result = service.buyProduct(1L);
                System.out.println(Thread.currentThread().getName() + ": " + result);
            };

            for (int i = 0; i < 10; i++) {
                new Thread(task).start();
            }
        };
    }
}