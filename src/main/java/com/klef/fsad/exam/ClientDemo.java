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

  Configuration cfg = new Configuration();
  cfg.configure();

  SessionFactory sf = cfg.buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  Hospital h = new Hospital();
  h.setName("Apollo Hospital");
  h.setDescription("Multi Speciality Hospital");
  h.setDate(new Date());
  h.setStatus("Active");

  session.save(h);

  tx.commit();

  System.out.println("Record Inserted Successfully");

  int id = h.getId();

  Hospital hospital = session.get(Hospital.class,id);

  System.out.println("Hospital ID: "+hospital.getId());
  System.out.println("Name: "+hospital.getName());
  System.out.println("Description: "+hospital.getDescription());
  System.out.println("Date: "+hospital.getDate());
  System.out.println("Status: "+hospital.getStatus());

  session.close();
  sf.close();
 }
}