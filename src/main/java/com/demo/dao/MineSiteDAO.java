package com.demo.dao;

import com.demo.entity.MineSite;
import com.demo.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class MineSiteDAO {

    public void save(MineSite mineSite) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(mineSite);
        tx.commit();
        session.close();
    }

    public MineSite getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        MineSite mine = session.get(MineSite.class, id);
        session.close();
        return mine;
    }

    public void update(MineSite mineSite) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(mineSite);
        tx.commit();
        session.close();
    }

    public void delete(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        MineSite mine = session.get(MineSite.class, id);
        if (mine != null) {
            session.delete(mine);
        }
        tx.commit();
        session.close();
    }
}
