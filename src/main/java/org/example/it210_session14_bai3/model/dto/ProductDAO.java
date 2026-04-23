package org.example.it210_session14_bai3.model.dto;

import org.example.it210_session14_bai3.model.entity.Product;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class ProductDAO {
    public Product findById(Session session, Long productId) {
        return session.find(Product.class, productId);
    }

    public void update(Session session, Product product) {
        session.merge(product);
    }
}