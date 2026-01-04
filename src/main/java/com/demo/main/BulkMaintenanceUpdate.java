package com.demo.main;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.demo.entity.Equipment;
import com.demo.util.HibernateUtil;

public class BulkMaintenanceUpdate {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Bulk Equipment Maintenance ===");

        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        try {

            String hql =
                "update Equipment e " +
                "set e.status = :status " +
                "where e.mineId = :mineId";

            Query<?> query = session.createQuery(hql);
            query.setParameter("status", Equipment.Status.MAINTENANCE);
            query.setParameter("mineId", mineId);

            int updatedCount = query.executeUpdate();

            tx.commit();

            System.out.println("✅ " + updatedCount +
                " equipment(s) moved to MAINTENANCE status.");

        } catch (Exception e) {
            tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
            sc.close();
        }
    }
}
