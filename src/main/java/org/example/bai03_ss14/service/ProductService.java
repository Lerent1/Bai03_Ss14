package org.example.bai03_ss14.service;

import lombok.RequiredArgsConstructor;
import org.example.bai03_ss14.model.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final SessionFactory sessionFactory;

    @Transactional
    public void save(Product product) {
        Session session = sessionFactory.getCurrentSession();
        session.persist(product);
    }
}