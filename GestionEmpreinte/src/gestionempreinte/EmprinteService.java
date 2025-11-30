/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gestionempreinte;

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
public class EmprinteService {
    public static Session getSession(){
        Configuration config =new Configuration().configure();
        SessionFactory sf=config.buildSessionFactory();
        return sf.openSession();
        
    }
    public static void addEmprunt(Empreinte ep){
        Session ses = getSession();
        Transaction tx = ses.beginTransaction();
        ses.merge(ep);
        tx.commit();
        ses.close();
    }
    
    public static void updateEmprunt(Empreinte ep){
        Session ses = getSession();
        Transaction tx = ses.beginTransaction();
        ses.update(ep);
        tx.commit();
        ses.close();
    }
    
    public static void deleteEmprunt(Empreinte ep){
        Session ses = getSession();
        Transaction tx = ses.beginTransaction();
        ses.delete(ep);
        tx.commit();
        ses.close();
    }
    
    public static List getEmpreintes(){
        Session ses = getSession();
        Query qrList = ses.createQuery("From Empreinte ORDER BY DateEmpreinte DESC");
        List empreintes = qrList.list();        
        return empreintes;        
    }
    
   public static List<Empreinte> getEmpruntsRetard(int nbJours) {
        Session ses = getSession();
        java.util.Date dateLimite = new java.util.Date(System.currentTimeMillis() - (nbJours * 24L * 60 * 60 * 1000));
        Query qrList = ses.createQuery(
            "FROM Empreinte e WHERE e.DateEmpreinte < :DateLimite and Dateretour is null"
        );
        qrList.setParameter("dateLimite", dateLimite);
        List emprunts = qrList.list();
        return emprunts;
    }    

}
