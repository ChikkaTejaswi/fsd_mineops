package com.demo.main;

import java.util.List;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.query.Query;
import com.demo.entity.SafetyIncident;
import com.demo.util.HibernateUtil;

public class OpenIncidentsQueue {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql =
            "from SafetyIncident s " +
            "where s.mineId = :mid and s.status = 'OPEN' " +
            "order by s.incidentDate desc";

        Query<SafetyIncident> query =
            session.createQuery(hql, SafetyIncident.class);
        query.setParameter("mid", mineId);

        List<SafetyIncident> list = query.list();

        for (SafetyIncident s : list) {
            System.out.println(
                s.getIncidentId() + " | " +
                s.getIncidentDate() + " | " +
                s.getType() + " | " +
                s.getSeverity() + " | " +
                s.getCost()
            );
        }

        session.close();
        sc.close();
    }
}
