package com.demo.main;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.demo.entity.ShiftLog;
import com.demo.entity.ShiftLog.ShiftType;
import com.demo.util.HibernateUtil;

public class CreateShiftLog {

    public static void main(String[] args) throws ParseException {

        Scanner sc = new Scanner(System.in);
        System.out.println("=== UC6 : Create Shift Log ===");

        System.out.print("Enter Shift ID: ");
        int shiftId = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Shift Date (yyyy-MM-dd): ");
        String dateStr = sc.nextLine();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date shiftDate = sdf.parse(dateStr); // convert string to Date

        System.out.print("Enter Shift Type (DAY / NIGHT): ");
        String shiftTypeInput = sc.nextLine();
        ShiftType shiftType = ShiftType.valueOf(shiftTypeInput.toUpperCase());

        System.out.print("Enter Supervisor ID: ");
        int supervisorId = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        ShiftLog existingShift = session.get(ShiftLog.class, shiftId);
        if (existingShift != null) {
            System.out.println("❌ Shift ID already exists.");
            tx.rollback();
        } else {
            ShiftLog shift = new ShiftLog();
            shift.setShiftId(shiftId);
            shift.setMineId(mineId);
            shift.setShiftDate(shiftDate);
            shift.setShiftType(shiftType);
            shift.setSupervisorId(supervisorId);

            session.save(shift);
            tx.commit();
            System.out.println("✅ Shift log created successfully.");
        }

        session.close();
        sc.close();
    }
}
