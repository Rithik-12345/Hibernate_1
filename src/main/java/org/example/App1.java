package org.example;
import org.hibernate.Session;

import org.hibernate.SessionFactory;

import org.hibernate.Transaction;
import org.hibernate.boot.registry.BootstrapServiceRegistryBuilder;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;

import org.hibernate.service.ServiceRegistry;

public class App1 {
    public static void main(String args[]){
        Alien1 telusko = new Alien1();  // Here we can also set new Alien1() to null beacause we are creating the object telusko down.

        Configuration con = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Alien1.class);

        SessionFactory sf = con.buildSessionFactory();

        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        telusko = (Alien1) session.get(Alien1.class,106);

        tx.commit();

        System.out.println(telusko);

    }
}
