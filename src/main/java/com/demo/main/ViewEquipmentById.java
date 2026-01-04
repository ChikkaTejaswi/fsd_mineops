package com.demo.main;

import java.util.Scanner;
import org.hibernate.Session;

import com.demo.entity.Equipment;
import com.demo.util.HibernateUtil;

public class ViewEquipmentById {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("=== UC7 : View Equipment Details ===");

        System.out.print("Enter Equipment ID: ");
        int equipmentId = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();
        Equipment eq = session.get(Equipment.class, equipmentId);

        if (eq == null) {
            System.out.println("❌ Equipment not found.");
        } else {
            System.out.println("Equipment ID : " + eq.getEquipmentId());
            System.out.println("Mine ID      : " + eq.getMineId());
            System.out.println("Name         : " + eq.getName());
            System.out.println("Type         : " + eq.getType());
            System.out.println("Status       : " + eq.getStatus());
            System.out.println("Purchase Date: " + eq.getPurchaseDate());
        }

        session.close();
        sc.close();
    }
}
