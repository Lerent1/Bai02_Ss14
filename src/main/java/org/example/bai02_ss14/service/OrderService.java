package org.example.bai02_ss14.service;

import org.example.bai02_ss14.HibernateUtils;
import org.example.bai02_ss14.model.Order;
import org.example.bai02_ss14.model.Product;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class OrderService {

    public void cancelOrder(Long orderId) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Order order = session.get(Order.class, orderId);
            if (order == null) {
                throw new RuntimeException("Đơn hàng không tồn tại!");
            }

            Product product = session.get(Product.class, order.getProductId());
            if (product == null) {
                throw new RuntimeException("Sản phẩm không tồn tại!");
            }

            order.setStatus("CANCELLED");

            product.setStock(product.getStock() + order.getQuantity());

            tx.commit();
            System.out.println("Hủy đơn và hoàn kho thành công!");

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());

            if (tx != null) {
                tx.rollback();
            }

        } finally {
            session.close();
        }
    }
}