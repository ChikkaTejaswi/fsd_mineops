package com.demo.dao;

import com.demo.entity.Worker;
import com.demo.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class WorkerDAO {

    public void save(Worker worker) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(worker);
        tx.commit();
        session.close();
    }

    public Worker getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Worker worker = session.get(Worker.class, id);
        session.close();
        return worker;
    }

    public void update(Worker worker) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(worker);
        tx.commit();
        session.close();
    }

    public void delete(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Worker worker = session.get(Worker.class, id);
        if (worker != null) session.delete(worker);
        tx.commit();
        session.close();
    }
}
