package currencyconverter.dao;
import java.sql.Connection;
import currencyconverter.datasource.MariaDbConnection;
import currencyconverter.entity.Currency;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import currencyconverter.datasource.MariaDbJpaConnection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CurrencyDao {
    public Currency getCurrency(String abbreviation) throws SQLException {
        String sql = "SELECT rate,name,abbreviation FROM currency WHERE abbreviation = ?";
        try (Connection connection = MariaDbConnection.getConnection(); PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, abbreviation);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next() == true) {
                    Currency currency = new Currency(rs.getString("abbreviation"), rs.getString("name"), rs.getDouble("rate"));
                    return currency;
                }
                throw new SQLException("Currency abbreviation not found");
            }
        }
    }

    public ArrayList<Currency> getAllCurrencies() throws SQLException {

        var entityManager= MariaDbJpaConnection.getEntityManager();
        try{
            var query = entityManager.createQuery("SELECT currency FROM Currency currency", Currency.class);
            ArrayList<Currency> currencies = new ArrayList<Currency>();
            currencies.addAll(query.getResultList());
            return currencies;
        }
        finally {
            entityManager.close();
        }
    }

    public double getExchangeRate(String abbreviation)throws SQLException{
        String sql = "SELECT rate FROM currency WHERE abbreviation = ?";
        try (Connection connection = MariaDbConnection.getConnection(); PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, abbreviation);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next() == true) {
                    return rs.getDouble("rate");
                }
                throw new SQLException("Currency abbreviation not found");
            }
        }

    }
    public void addCurrency(Currency currency){
        EntityManager entityManager = MariaDbJpaConnection.getEntityManager();
        var transaction = entityManager.getTransaction();
        transaction.begin();
        entityManager.persist(currency);
        transaction.commit();
        entityManager.close();

    }

    }

