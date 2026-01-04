package com.demo.dao;

import com.demo.entity.ProductionLog;
import com.demo.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ProductionLogDAO {

    public void save(ProductionLog log) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(log);
        tx.commit();
        session.close();
    }

    public ProductionLog getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        ProductionLog log = session.get(ProductionLog.class, id);
        session.close();
        return log;
    }

    public void update(ProductionLog log) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(log);
        tx.commit();
        session.close();
    }

    public void delete(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        ProductionLog log = session.get(ProductionLog.class, id);
        if (log != null) session.delete(log);
        tx.commit();
        session.close();
    }
}
