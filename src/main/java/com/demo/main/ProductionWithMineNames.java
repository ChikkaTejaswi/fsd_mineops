package com.demo.main;

import java.util.List;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.query.Query;
import com.demo.util.HibernateUtil;

public class ProductionWithMineNames {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Month (1-12): ");
        int m = sc.nextInt();

        System.out.print("Enter Year: ");
        int y = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select m.name, sum(p.tonnes) " +
            "from MineSite m, ProductionLog p " +
            "where m.mineId = p.mineId " +
            "and month(p.logDate)=:m " +
            "and year(p.logDate)=:y " +
            "group by m.name " +
            "order by sum(p.tonnes) desc";

        Query<Object[]> query = session.createQuery(hql, Object[].class);
        query.setParameter("m", m);
        query.setParameter("y", y);

        List<Object[]> list = query.list();

        System.out.println("\nMine Name | Total Tonnes");
        for (Object[] row : list) {
            System.out.println(row[0] + " | " + row[1]);
        }

        session.close();
        sc.close();
    }
}
