package org.example.it210_session14_bai3.service.impl;

import org.example.it210_session14_bai3.model.dto.OrderDAO;
import org.example.it210_session14_bai3.model.dto.ProductDAO;
import org.example.it210_session14_bai3.model.entity.Order;
import org.example.it210_session14_bai3.model.entity.Product;
import org.example.it210_session14_bai3.service.FlashSaleService;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.OptimisticLockException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FlashSaleServiceImpl implements FlashSaleService {

    @Autowired
    private ProductDAO productDAO;

    @Autowired
    private OrderDAO orderDAO;

    @Autowired
    private EntityManagerFactory entityManagerFactory;

    @Override
    public void processFlashSale(Long productId, Long userId, int quantity) {
        SessionFactory sessionFactory = entityManagerFactory.unwrap(SessionFactory.class);
        Session session = sessionFactory.openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            // 1. Kiểm tra tồn kho
            Product product = productDAO.findById(session, productId);
            if (product == null) {
                throw new RuntimeException("Sản phẩm không tồn tại!");
            }
            if (product.getStock() < quantity) {
                throw new RuntimeException("Rất tiếc! Sản phẩm đã hết hàng.");
            }

            product.setStock(product.getStock() - quantity);
            productDAO.update(session, product);

            session.flush();

            // 3. Tạo đơn hàng
            Order order = new Order();
            order.setProductId(productId);
            order.setUserId(userId);
            order.setStatus("SUCCESS");
            orderDAO.save(session, order);

            // 4. Xác nhận giao dịch
            transaction.commit();
            System.out.println("User " + userId + " săn sale thành công!");

        } catch (OptimisticLockException e) {
            // Lỗi này xảy ra khi có người khác đã nhanh tay trừ kho trước
            if (transaction != null) transaction.rollback();
            throw new RuntimeException("Hệ thống đang bận, vui lòng thử lại sau!");

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException(e.getMessage());

        } finally {
            if (session != null) session.close();
        }
    }
}