package com.demo.main;

import java.util.List;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.query.Query;
import com.demo.util.HibernateUtil;

public class MonthlyProductionRanking {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("=== Monthly Production Ranking ===");

        System.out.print("Enter Month (1-12): ");
        int month = sc.nextInt();

        System.out.print("Enter Year (YYYY): ");
        int year = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
                "select p.mineId, sum(p.tonnes) " +
                "from ProductionLog p " +
                "where month(p.logDate) = :m " +
                "and year(p.logDate) = :y " +
                "group by p.mineId " +
                "order by sum(p.tonnes) desc";


        Query<Object[]> q = session.createQuery(hql, Object[].class);
        q.setParameter("m", month);
        q.setParameter("y", year);

        List<Object[]> list = q.list();

        System.out.println("Mine ID | Total Tonnes");
        for (Object[] r : list)
            System.out.println(r[0] + " | " + r[1]);

        session.close();
        sc.close();
    }
}
