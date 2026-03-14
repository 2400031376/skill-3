package com.klef.fsad.demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.klef.fsad.entity.Product;
import com.klef.fsad.loader.ProductDataLoader;
import com.klef.fsad.util.HibernateUtil;

public class HQLDemo {

 public static void main(String[] args){

  SessionFactory factory=HibernateUtil.getSessionFactory();
  Session session=factory.openSession();

  ProductDataLoader.loadSampleProducts(session);

  Query<Product> query=session.createQuery("FROM Product p ORDER BY p.price ASC",Product.class);

  List<Product> list=query.list();

  System.out.println("Products sorted by price:");

  for(Product p:list){
   System.out.println(p);
  }

  session.close();
  factory.close();
 }
}