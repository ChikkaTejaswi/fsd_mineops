package com.demo.main;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.demo.util.HibernateUtil;

public class EquipmentBreakdownWithNames {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select e.name, count(u.usageId) " +
            "from Equipment e, EquipmentUsage u " +
            "where e.equipmentId = u.equipmentId " +
            "and e.mineId = :mid " +
            "and u.breakdown = 'Y' " +
            "group by e.name " +
            "order by count(u.usageId) desc";

        Query<Object[]> query = session.createQuery(hql, Object[].class);
        query.setParameter("mid", mineId);

        List<Object[]> list = query.list();

        System.out.println("\nEquipment Name | Breakdown Count");
        for (Object[] row : list) {
            System.out.println(row[0] + " | " + row[1]);
        }

        session.close();
        sc.close();
    }
}
