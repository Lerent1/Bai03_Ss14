package org.example.bai03_ss14.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.bai03_ss14.model.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final SessionFactory sessionFactory;

    @Transactional
    public String buyProduct(Long productId) {
        try {
            Session session = sessionFactory.getCurrentSession();

            Product product = session.get(Product.class, productId);

            if (product.getStock() <= 0) {
                return "Hết hàng";
            }

            product.setStock(product.getStock() - 1);
            session.merge(product);

            return "Đặt hàng thành công";

        } catch (org.hibernate.StaleObjectStateException | jakarta.persistence.OptimisticLockException e) {
            return "Hệ thống đang bận, vui lòng thử lại";
        }
    }
}
