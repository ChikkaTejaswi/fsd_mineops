package com.demo.main;

import java.util.Scanner;
import org.hibernate.Session;

import com.demo.entity.MineSite;
import com.demo.util.HibernateUtil;

public class ViewMineById {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("=== UC6 : View Mine Details ===");

        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();
        MineSite mine = session.get(MineSite.class, mineId);

        if (mine == null) {
            System.out.println("❌ Mine not found.");
        } else {
            System.out.println("Mine ID   : " + mine.getMineId());
            System.out.println("Name      : " + mine.getName());
            System.out.println("Location  : " + mine.getLocation());
            System.out.println("Status    : " + mine.getStatus());
        }

        session.close();
        sc.close();
    }
}
