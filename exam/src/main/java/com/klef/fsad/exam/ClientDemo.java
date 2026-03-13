package com.klef.fsad.exam;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Ticket t1 = new Ticket(100, "Priya", "2026-03-13", "Booked", "Hyderabad", "Chennai");
        Ticket t2 = new Ticket(105, "Honey", "2026-03-14", "Pending", "Delhi", "Mumbai");

        session.persist(t1);
        session.persist(t2);

        System.out.println("Records inserted successfully");

        tx.commit();

        Transaction tx2 = session.beginTransaction();

        String hql = "update Ticket set name=?0, status=?1 where id=?2";
        Query query = session.createQuery(hql);
        query.setParameter(0, "Princess");
        query.setParameter(1, "Confirmed");
        query.setParameter(2, 101);

        int n = query.executeUpdate();

        System.out.println(n + " record updated successfully");

        tx2.commit();

        session.close();
        sf.close();
    }
}