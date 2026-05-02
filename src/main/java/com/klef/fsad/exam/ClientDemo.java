package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Shipment sp = new Shipment(101, "Mobile", "02-05-2026", "Pending");
        session.save(sp);

        System.out.println("Shipment inserted successfully");

        Query q = session.createQuery("delete from Shipment where id = :sid");
        q.setParameter("sid", 101);

        int count = q.executeUpdate();

        System.out.println(count + " shipment deleted successfully");

        tx.commit();

        session.close();
        sf.close();
    }
}
