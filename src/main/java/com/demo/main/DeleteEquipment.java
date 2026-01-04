package com.demo.main;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.demo.entity.Equipment;
import com.demo.util.HibernateUtil;

public class DeleteEquipment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("=== UC9 : Delete Equipment ===");

        System.out.print("Enter Equipment ID: ");
        int equipmentId = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Equipment eq = session.get(Equipment.class, equipmentId);

        if (eq == null) {
            System.out.println("❌ Equipment not found.");
            tx.rollback();
        } else {
            session.delete(eq);
            tx.commit();
            System.out.println("✅ Equipment deleted successfully.");
        }

        session.close();
        sc.close();
    }
}
