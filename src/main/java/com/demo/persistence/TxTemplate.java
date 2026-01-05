package com.demo.persistence;

import org.hibernate.Session;
import org.hibernate.Transaction;


public final class TxTemplate {
    private TxTemplate() {}

    public static <T> T execute(TxCallback<T> cb) {
        Session session = HibernateSessionManager.get();
        if (session == null) throw new IllegalStateException("No session bound (OSIV missing?)");

        Transaction tx = session.getTransaction();
        boolean owner = !tx.isActive();
        
        if(owner) tx.begin();
        
        try {
            T result = cb.doInTx(session);
            if(owner) tx.commit();
            return result;
        } catch (RuntimeException e) {
            rollbackAndClear(owner, tx);
            throw e;
        } catch (Exception e) {
            rollbackAndClear(owner, tx);
            throw new RuntimeException(e);
        }

    }
    
  
    @FunctionalInterface
    public interface TxCallback<T> {
        T doInTx(Session session);
    }
    
    private static void rollbackAndClear(boolean owner, Transaction tx) {
        if (owner && tx != null && tx.isActive()) {
            try { tx.rollback(); } catch (RuntimeException ignore) {}
        }
        HibernateSessionManager.clearCurrentSession();
    }

    
 
}
