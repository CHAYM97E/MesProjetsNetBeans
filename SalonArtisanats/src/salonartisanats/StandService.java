/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package salonartisanats;

import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 *
 * @author Chaymae.ELHAMZAOUI
 */
public class StandService {
    public static Session getSession(){
        Configuration config =new Configuration().configure();
        SessionFactory sf=config.buildSessionFactory();
        return sf.openSession();
        
    }
    public static void addStand(Stand st){
        Session ses = getSession();
        Transaction tx = ses.beginTransaction();
        ses.merge(st);
        tx.commit();
        ses.close();
    }
    public static List getStands(){
        Session ses = getSession();
        Query qrList = ses.createQuery("From Stand ORDER BY prix DESC");
        List Stands = qrList.list();        
        return Stands;        
    }
    
    public static void deleteStand(Stand st){
        Session ses = getSession();
        Transaction tx = ses.beginTransaction();
        ses.delete(st);
        tx.commit();
        ses.close();
    }

 
}
