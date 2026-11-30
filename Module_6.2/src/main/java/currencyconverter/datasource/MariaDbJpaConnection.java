package currencyconverter.datasource;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityManager;

public class MariaDbJpaConnection {
    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("CurrencyConverterUnit");

    public static EntityManager getEntityManager(){
        EntityManager entityManager = emf.createEntityManager();
        return entityManager;
    }
}

