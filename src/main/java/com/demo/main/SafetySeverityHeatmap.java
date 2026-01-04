package com.demo.main;

import java.util.List;
import java.util.Scanner;
import java.util.Date;
import java.text.SimpleDateFormat;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.demo.util.HibernateUtil;

public class SafetySeverityHeatmap {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        System.out.print("Enter From Date (YYYY-MM-DD): ");
        Date from = sdf.parse(sc.nextLine());

        System.out.print("Enter To Date (YYYY-MM-DD): ");
        Date to = sdf.parse(sc.nextLine());

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "select s.mineId, s.severity, count(s.incidentId) " +
            "from SafetyIncident s " +
            "where s.incidentDate between :from and :to " +
            "group by s.mineId, s.severity " +
            "order by s.mineId, s.severity desc";

        Query<Object[]> query = session.createQuery(hql, Object[].class);
        query.setParameter("from", from);
        query.setParameter("to", to);

        List<Object[]> list = query.list();

        System.out.println("\nMineId | Severity | Count");
        for (Object[] row : list) {
            System.out.println(row[0] + " | " + row[1] + " | " + row[2]);
        }

        session.close();
        sc.close();
    }
}
