package com.demo.main;

import java.util.List;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.query.Query;
import com.demo.util.HibernateUtil;

public class IncidentCostHotspots {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Month: ");
        int m = sc.nextInt();

        System.out.print("Enter Year: ");
        int y = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select s.mineId, sum(s.cost) " +
            "from SafetyIncident s " +
            "where month(s.incidentDate)=:m and year(s.incidentDate)=:y " +
            "group by s.mineId " +
            "order by sum(s.cost) desc";

        Query<Object[]> query = session.createQuery(hql, Object[].class);
        query.setParameter("m", m);
        query.setParameter("y", y);

        List<Object[]> list = query.list();

        System.out.println("\nMine ID | Total Cost");
        for (Object[] row : list) {
            System.out.println(row[0] + " | " + row[1]);
        }

        session.close();
        sc.close();
    }
}
