package com.demo.main;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.demo.entity.MineSite;
import com.demo.entity.MineSite.Status;
import com.demo.util.HibernateUtil;

public class RegisterMine{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== UC1 : Register Mine Site ===");

        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Mine Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Location: ");
        String location = sc.nextLine();

        System.out.print("Enter Status (ACTIVE / INACTIVE): ");
        String statusInput = sc.nextLine();

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        MineSite existingMine = session.get(MineSite.class, mineId);

        if (existingMine != null) {
            System.out.println("❌ Mine already exists. Registration failed.");
            tx.rollback();
        } else {
            MineSite mine = new MineSite();
            mine.setMineId(mineId);
            mine.setName(name);
            mine.setLocation(location);
            mine.setStatus(Status.valueOf(statusInput.toUpperCase()));

            session.save(mine);
            tx.commit();
            System.out.println("✅ Mine registered successfully.");
        }

        session.close();
        sc.close();
    }
}
