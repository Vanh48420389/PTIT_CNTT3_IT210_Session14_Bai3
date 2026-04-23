package org.example.it210_session14_bai3.model.dto;

import org.example.it210_session14_bai3.model.entity.Order;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class OrderDAO {
    public void save(Session session, Order order) {
        session.persist(order); // Dùng persist để tạo mới Order
    }
}