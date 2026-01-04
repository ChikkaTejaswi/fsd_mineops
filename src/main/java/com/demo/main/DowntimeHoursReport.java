package com.demo.main;

import java.util.List;
import java.util.Scanner;
import java.util.Date;
import java.text.SimpleDateFormat;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.demo.util.HibernateUtil;

public class DowntimeHoursReport {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();
        sc.nextLine();

        System.out.print("From Date: ");
        Date from = sdf.parse(sc.nextLine());

        System.out.print("To Date: ");
        Date to = sdf.parse(sc.nextLine());

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select u.equipmentId, sum(u.downtimeHours) " +
            "from EquipmentUsage u " +
            "where u.mineId = :mid " +
            "and u.usageDate between :f and :t " +
            "group by u.equipmentId " +
            "order by sum(u.downtimeHours) desc";

        Query<Object[]> query = session.createQuery(hql, Object[].class);
        query.setParameter("mid", mineId);
        query.setParameter("f", from);
        query.setParameter("t", to);

        List<Object[]> list = query.list();

        System.out.println("\nEquipment ID | Downtime Hours");
        for (Object[] row : list) {
            System.out.println(row[0] + " | " + row[1]);
        }

        session.close();
        sc.close();
    }
}