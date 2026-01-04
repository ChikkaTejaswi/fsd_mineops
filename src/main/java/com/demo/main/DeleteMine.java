package com.demo.main;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.demo.entity.MineSite;
import com.demo.util.HibernateUtil;

public class DeleteMine {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("=== UC8 : Delete Mine ===");

        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        MineSite mine = session.get(MineSite.class, mineId);

        if (mine == null) {
            System.out.println("❌ Mine not found.");
            tx.rollback();
        } else {
            session.delete(mine);
            tx.commit();
            System.out.println("✅ Mine deleted successfully.");
        }

        session.close();
        sc.close();
    }
}
