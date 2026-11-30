package currencyconverter;

import currencyconverter.dao.CurrencyDao;
import currencyconverter.entity.Currency;

import java.sql.SQLException;
import java.util.ArrayList;

public class JpaConnectionTest {
    public static void main(String[] args) throws SQLException {
        var entityManager = currencyconverter.datasource.MariaDbJpaConnection.getEntityManager();

        System.out.println("JPA connection successful!");

        entityManager.close();

        CurrencyDao currencyDao= new CurrencyDao();

        ArrayList<Currency> currencies = currencyDao.getAllCurrencies();

        System.out.println(currencies);
    }
}
