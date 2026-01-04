package com.demo.main;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.demo.entity.SafetyIncident;
import com.demo.util.HibernateUtil;

public class LatestIncidentsPaging {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();

        System.out.print("Enter Page Number: ");
        int pageNo = sc.nextInt();

        System.out.print("Enter Page Size: ");
        int pageSize = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "from SafetyIncident s " +
            "where s.mineId = :mid " +
            "order by s.incidentDate desc";

        Query<SafetyIncident> query =
            session.createQuery(hql, SafetyIncident.class);

        query.setParameter("mid", mineId);
        query.setFirstResult((pageNo - 1) * pageSize);
        query.setMaxResults(pageSize);

        List<SafetyIncident> list = query.list();

        for (SafetyIncident s : list) {
            System.out.println(
                s.getIncidentId() + " | " +
                s.getIncidentDate() + " | " +
                s.getType() + " | " +
                s.getSeverity() + " | " +
                s.getStatus()
            );
        }

        session.close();
        sc.close();
    }
}
