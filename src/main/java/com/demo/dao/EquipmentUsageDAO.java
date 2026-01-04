package com.demo.dao;

import com.demo.entity.EquipmentUsage;
import com.demo.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class EquipmentUsageDAO {

    public void save(EquipmentUsage usage) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(usage);
        tx.commit();
        session.close();
    }

    public EquipmentUsage getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        EquipmentUsage usage = session.get(EquipmentUsage.class, id);
        session.close();
        return usage;
    }

    public void update(EquipmentUsage usage) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(usage);
        tx.commit();
        session.close();
    }

    public void delete(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        EquipmentUsage usage = session.get(EquipmentUsage.class, id);
        if (usage != null) session.delete(usage);
        tx.commit();
        session.close();
    }
}
