package currencyconverter.dao;

import currencyconverter.datasource.MariaDbJpaConnection;
import currencyconverter.entity.Transaction;
import jakarta.persistence.EntityManager;

public class TransactionDao {

    public void addTransaction(Transaction transaction){
       EntityManager em =  MariaDbJpaConnection.getEntityManager();
       em.getTransaction().begin();
       em.persist(transaction);
       em.getTransaction().commit();
    }


}
