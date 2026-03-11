package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.klu.util.HibernateUtil;

import java.time.LocalDate;
import java.util.List;

public class ClientDemo {

    public static void main(String[] args) {
        // Insert sample records
        insertServices();

        // Update using HQL named parameters
        updateServiceNameAndStatus(1L, "Updated Service Name", "COMPLETED");

        // Show all services
        listServices();

        // Close SessionFactory
        HibernateUtil.getSessionFactory().close();
    }

    private static void insertServices() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Service s1 = new Service("Service A", LocalDate.now(), "PENDING", "First service");
        Service s2 = new Service("Service B", LocalDate.now().plusDays(1), "IN_PROGRESS", "Second service");

        session.persist(s1);
        session.persist(s2);

        tx.commit();
        session.close();

        System.out.println("Inserted services: " + s1 + ", " + s2);
    }

    private static void updateServiceNameAndStatus(Long id, String newName, String newStatus) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        String hql = "update Service set name = :name, status = :status where id = :id";
        Query<?> query = session.createQuery(hql);
        query.setParameter("name", newName);
        query.setParameter("status", newStatus);
        query.setParameter("id", id);
        int rows = q.executeUpdate();

        int rows = query.executeUpdate();

        tx.commit();
        session.close();

        System.out.println("Rows updated: " + rows);
    }

    private static void listServices() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Service> list = session.createQuery("from Service", Service.class).list();
        session.close();

        System.out.println("Services in DB:");
        for (Service s : list) {
            System.out.println(s);
        }
    }
}
