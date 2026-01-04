package com.demo.main;

import java.util.List;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.query.Query;
import com.demo.util.HibernateUtil;

public class EquipmentBreakdownLeaderboard {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select u.equipmentId, count(u.usageId) " +
            "from EquipmentUsage u " +
            "where u.mineId = :mid and u.breakdown = 'Y' " +
            "group by u.equipmentId " +
            "order by count(u.usageId) desc";

        Query<Object[]> query = session.createQuery(hql, Object[].class);
        query.setParameter("mid", mineId);

        List<Object[]> list = query.list();

        System.out.println("\nEquipment ID | Breakdown Count");
        for (Object[] row : list) {
            System.out.println(row[0] + " | " + row[1]);
        }

        session.close();
        sc.close();
    }
}
