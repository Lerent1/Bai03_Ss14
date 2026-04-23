package org.example.bai03_ss14.service;

import org.example.bai03_ss14.model.Order;
import org.example.bai03_ss14.model.Product;
import org.example.bai03_ss14.repository.OrderRepository;
import org.example.bai03_ss14.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FlashSaleService {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public FlashSaleService(ProductRepository productRepository, OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public void buyProduct(Long productId, int quantity) {
        Product product = productRepository.findByIdForUpdate(productId);

        if (product == null) {
            throw new RuntimeException("Sản phẩm không tồn tại!");
        }

        if (product.getStock() < quantity) {
            throw new RuntimeException("Hết hàng!");
        }

        product.setStock(product.getStock() - quantity);

        Order order = new Order(productId, quantity);
        orderRepository.save(order);

        System.out.println(Thread.currentThread().getName() + " → Mua thành công!");
    }
}