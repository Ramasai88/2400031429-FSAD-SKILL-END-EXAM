package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        // Create SessionFactory
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

       //Insertion Part
        Inventory item = new Inventory(
                "Laptop",
                "Dell i7 Laptop",
                new Date(),
                "Available"
        );

        session.save(item);
        System.out.println("Record Inserted Successfully!");

      
        
        //Deletion Part
        int deleteId = item.getId();  

        Inventory deleteItem = session.get(Inventory.class, deleteId);

        if(deleteItem != null)
        {
            session.delete(deleteItem);
            System.out.println("Record Deleted Successfully!");
        }
        else
        {
            System.out.println("Record Not Found!");
        }

        tx.commit();

        session.close();
        factory.close();
    }
}