package com.demo.dao;

import com.demo.entity.ShiftLog;
import com.demo.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ShiftLogDAO {

    public void save(ShiftLog shift) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(shift);
        tx.commit();
        session.close();
    }

    public ShiftLog getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        ShiftLog shift = session.get(ShiftLog.class, id);
        session.close();
        return shift;
    }

    public void update(ShiftLog shift) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(shift);
        tx.commit();
        session.close();
    }

    public void delete(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        ShiftLog shift = session.get(ShiftLog.class, id);
        if (shift != null) session.delete(shift);
        tx.commit();
        session.close();
    }
}
