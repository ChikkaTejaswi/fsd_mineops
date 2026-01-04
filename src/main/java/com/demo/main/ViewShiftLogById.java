package com.demo.main;

import java.util.Scanner;
import org.hibernate.Session;

import com.demo.entity.ShiftLog;
import com.demo.util.HibernateUtil;

public class ViewShiftLogById {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("=== UC10 : View Shift Log ===");

        System.out.print("Enter Shift ID: ");
        int shiftId = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();
        ShiftLog log = session.get(ShiftLog.class, shiftId);

        if (log == null) {
            System.out.println("❌ Shift log not found.");
        } else {
            System.out.println("Shift ID     : " + log.getShiftId());
            System.out.println("Mine ID      : " + log.getMineId());
            System.out.println("Shift Date   : " + log.getShiftDate());
            System.out.println("Shift Type   : " + log.getShiftType());
            System.out.println("Supervisor ID: " + log.getSupervisorId());
        }

        session.close();
        sc.close();
    }
}
