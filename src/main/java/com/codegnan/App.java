package com.codegnan;



import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.SharedSessionContract;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import com.codegnan.entity.Commodity;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	StandardServiceRegistry registry=null;
    	SessionFactory sessionFactory=null;
    	try {
    		
    		registry=new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
    		Metadata metadata=new MetadataSources(registry)
	                   .getMetadataBuilder()
	                   .build();
    		sessionFactory = (SessionFactory) metadata.getSessionFactoryBuilder().build();
          try (Session session = ((org.hibernate.SessionFactory) sessionFactory).openSession()){
        	  Transaction tx=null;
        	  try {
                  // 5️ Begin Transaction
                  tx = (Transaction) session.beginTransaction();
                  // 6️ Create and persist employee
                  Commodity c1=new Commodity();
                  c1.setName("Laptop");
                  c1.setStock(2);
                  c1.setPrice(45000);
                  session.persist(c1);
                  // 7️ Commit Transaction
                  tx.commit();
                  System.out.println("\n Record updated successfully!");
                  System.out.println(c1);
              }catch (Exception ex) {
                  if (tx != null) {
                      tx.rollback();
                  }
                  System.out.println(" Transaction failed: " + ex.getMessage());
                  ex.printStackTrace();
              }
          }
        }catch (Exception e) {
	           System.out.println(" Hibernate setup failed: " + e.getMessage());
	           e.printStackTrace();
	       } finally {
	           // 8  ️Always close in finally with braces
	           if (sessionFactory != null) {
	               ((SharedSessionContract) sessionFactory).close();
	           }
	           if (registry != null) {
	               StandardServiceRegistryBuilder.destroy(registry);
	           }
	       }
        
    }
}
