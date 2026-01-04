package com.demo.main;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.demo.entity.Equipment;
import com.demo.util.HibernateUtil;

public class UpdateEquipmentStatus {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("=== UC5 : Update Equipment Status ===");

        System.out.print("Enter Equipment ID: ");
        int equipmentId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Status (WORKING / MAINTENANCE / BROKEN): ");
        String statusInput = sc.nextLine().toUpperCase();

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Equipment eq = session.get(Equipment.class, equipmentId);

        if (eq == null) {
            System.out.println("❌ Equipment not found.");
            tx.rollback();
        } else {
            eq.setStatus(Equipment.Status.valueOf(statusInput));
            session.update(eq);
            tx.commit();
            System.out.println("✅ Equipment status updated.");
        }

        session.close();
        sc.close();
    }
}
