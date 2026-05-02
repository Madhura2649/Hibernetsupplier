package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        // Create SessionFactory
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        // Open Session
        Session session = factory.openSession();

        // ================= INSERT =================
        session.beginTransaction();

        Supplier s = new Supplier(
                "ABC Supplier",
                "Electronics Supplier",
                new Date(),
                "Active"
        );

        session.save(s);

        session.getTransaction().commit();
        System.out.println("Inserted Successfully!");

        int id = s.getId();

        // ================= UPDATE =================
        session.beginTransaction();

        Supplier sup = session.get(Supplier.class, id);

        if (sup != null) {
            sup.setName("Updated Supplier");
            sup.setStatus("Inactive");

            session.update(sup);
            System.out.println("Updated Successfully!");
        }

        session.getTransaction().commit();

        session.close();
        factory.close();
    }
}