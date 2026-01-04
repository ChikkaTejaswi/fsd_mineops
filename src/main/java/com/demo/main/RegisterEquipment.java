package com.demo.main;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.demo.entity.Equipment;
import com.demo.util.HibernateUtil;

public class RegisterEquipment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("=== UC3 : Register Equipment ===");

        try {
            System.out.print("Enter Equipment ID: ");
            int equipmentId = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Enter Mine ID: ");
            int mineId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Equipment Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Equipment Type (HEAVY / LIGHT / ELECTRICAL): ");
            String typeInput = sc.nextLine().toUpperCase();

            System.out.print("Enter Status (WORKING / MAINTENANCE / BROKEN): ");
            String statusInput = sc.nextLine().toUpperCase();

            System.out.print("Enter Purchase Date (YYYY-MM-DD): ");
            String dateInput = sc.nextLine();

            // Parse date
            Date purchaseDate = null;
            try {
                purchaseDate = new SimpleDateFormat("yyyy-MM-dd").parse(dateInput);
            } catch (ParseException e) {
                System.out.println("❌ Invalid date format. Use YYYY-MM-DD.");
                return;
            }

            Session session = HibernateUtil.getSessionFactory().openSession();
            Transaction tx = session.beginTransaction();

            // Check if equipment exists
            Equipment existing = session.get(Equipment.class, equipmentId);
            if (existing != null) {
                System.out.println("❌ Equipment already exists.");
                tx.rollback();
            } else {
                // Create new equipment
                Equipment eq = new Equipment();
                eq.setEquipmentId(equipmentId);
                eq.setMineId(mineId);
                eq.setName(name);
                eq.setType(Equipment.Type.valueOf(typeInput));
                eq.setStatus(Equipment.Status.valueOf(statusInput));
                eq.setPurchaseDate(purchaseDate);

                session.save(eq);
                tx.commit();
                System.out.println("✅ Equipment registered successfully.");
            }

            session.close();

        } catch (IllegalArgumentException e) {
            System.out.println("❌ Invalid enum value entered. Check type or status.");
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
