package org.example;
import org.hibernate.Session;

import org.hibernate.SessionFactory;

import org.hibernate.Transaction;
import org.hibernate.boot.registry.BootstrapServiceRegistryBuilder;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;

import org.hibernate.service.ServiceRegistry;

public class App {
    public static void main(String args[]){
        Alien telusko = new Alien();
        telusko.setaid(102);
        telusko.setAname("George");
        telusko.setColor("Pink");

        Configuration con = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Alien.class);

        SessionFactory sf = con.buildSessionFactory();

        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        session.save(telusko);

        tx.commit();

    }
}
