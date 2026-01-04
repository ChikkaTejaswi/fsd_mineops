package com.demo.dao;

import com.demo.entity.SafetyIncident;
import com.demo.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class SafetyIncidentDAO {

    public void save(SafetyIncident incident) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(incident);
        tx.commit();
        session.close();
    }

    public SafetyIncident getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        SafetyIncident incident = session.get(SafetyIncident.class, id);
        session.close();
        return incident;
    }

    public void update(SafetyIncident incident) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(incident);
        tx.commit();
        session.close();
    }

    public void delete(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        SafetyIncident incident = session.get(SafetyIncident.class, id);
        if (incident != null) session.delete(incident);
        tx.commit();
        session.close();
    }
}
