package com.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {

        // Create Configuration
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        // Create SessionFactory
        SessionFactory factory = cfg.buildSessionFactory();

        // Open Session
        Session session = factory.openSession();

        // Begin Transaction
        Transaction tx = session.beginTransaction();

        // Create Student object
        Student s1 = new Student("Darshana", "darshana@gmail.com", 20, "Computer");
        Student s2 = new Student("Tanmay", "tanmay@gmail.com", 16, "AI&DS");
        Student s3 = new Student("Harsheeta", "harsheeta@gmail.com", 24, "IT");
        Student s4 = new Student("Bhavesh", "bhavesh@gmail.com", 25, "AI&ML");

        // Save student
        session.save(s1);
        session.save(s2);
        session.save(s3);
        session.save(s4);

        // Commit transaction
        tx.commit();

        // Close session
        session.close();
        factory.close();

        System.out.println("Student record inserted successfully!");
    }
}
