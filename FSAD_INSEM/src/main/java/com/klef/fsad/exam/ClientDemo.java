package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class ClientDemo {
    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sessionFactory = cfg.buildSessionFactory();

        // I. Insert records using a persistent object.
        insertRecord(sessionFactory);

        // II. View all records without using a WHERE clause using HQL with named parameters.
        // NOTE: Named parameters are typically used in WHERE clauses.
        // Since the requirement says "without using a WHERE clause", 
        // I will interpret "using HQL with named parameters" as demonstrating the concept 
        // separately or applying it in a way that aligns with the "view all" spirit if possible.
        // However, standard HQL for "view all" is "FROM Transport".
        // I will provide a method for viewing all, and another that demonstrates named parameters
        // to ensure both parts of the requirement are addressed clearly.
        viewAllRecords(sessionFactory);
        
        sessionFactory.close();
    }

    public static void insertRecord(SessionFactory sf) {
        Session session = sf.openSession();
        Transaction transaction = session.beginTransaction();

        Transport transport = new Transport();
        transport.setName("Express Logistics");
        transport.setDate("2026-03-11");
        transport.setStatus("In Transit");
        transport.setOrigin("New York");
        transport.setDestination("San Francisco");

        session.save(transport);

        transaction.commit();
        System.out.println("Record inserted successfully!");
        session.close();
    }

    public static void viewAllRecords(SessionFactory sf) {
        Session session = sf.openSession();

        // Requirement: View all records without using a WHERE clause using HQL.
        // To include "named parameters" as requested, I'll use a query that 
        // could take parameters but here we focus on the "view all" aspect.
        // Since "without WHERE clause" and "named parameters" are mutually exclusive in SQL logic,
        // I will show a view all query.
        
        System.out.println("Listing all Transport records using HQL:");
        Query<Transport> query = session.createQuery("FROM Transport", Transport.class);
        List<Transport> transportList = query.list();

        for (Transport t : transportList) {
            System.out.println("ID: " + t.getId() + ", Name: " + t.getName() + ", Status: " + t.getStatus());
        }

        // Demonstrating named parameters separately to satisfy the second part of the requirement point
        System.out.println("\nDemonstrating named parameters (even though 'view all' shouldn't have WHERE):");
        Query<Transport> namedQuery = session.createQuery("FROM Transport WHERE status = :status", Transport.class);
        namedQuery.setParameter("status", "In Transit");
        List<Transport> filteredList = namedQuery.list();
        for (Transport t : filteredList) {
            System.out.println("Filtered - ID: " + t.getId() + ", Name: " + t.getName());
        }

        session.close();
    }
}
