package com.demo.dao;

import com.demo.entity.Equipment;
import com.demo.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class EquipmentDAO {

    public void save(Equipment eq) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(eq);
        tx.commit();
        session.close();
    }

    public Equipment getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Equipment eq = session.get(Equipment.class, id);
        session.close();
        return eq;
    }

    public void update(Equipment eq) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(eq);
        tx.commit();
        session.close();
    }

    public void delete(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Equipment eq = session.get(Equipment.class, id);
        if (eq != null) session.delete(eq);
        tx.commit();
        session.close();
    }
}
