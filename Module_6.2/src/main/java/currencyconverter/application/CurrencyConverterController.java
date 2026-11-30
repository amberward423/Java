package currencyconverter.application;
import currencyconverter.dao.CurrencyDao;
import currencyconverter.CurrencyConverter;
import currencyconverter.entity.Currency;

import java.sql.SQLException;
import java.util.ArrayList;

public class CurrencyConverterController {
    private CurrencyConverter currencyConverter = new CurrencyConverter();
    private CurrencyDao currencyDao = new CurrencyDao();
    public CurrencyConverterController(){

    }
    public double convertCurrency(double amount, Currency source, Currency target)throws SQLException{
       double fromRate = getExchangeRate(source.getAbbreviation());
       double toRate = getExchangeRate(target.getAbbreviation());
       double newAmount = currencyConverter.convert(amount, fromRate, toRate);
        return newAmount;
    }
    public Currency getCurrency(String abbreviation){
        try {
            return currencyDao.getCurrency(abbreviation);
        } catch (SQLException e) {
            return null;
        }

    }


    public ArrayList<Currency> getCurrencies(){
        try{
            return currencyDao.getAllCurrencies();
        } catch (SQLException e) {
            ArrayList<Currency> currencies = new ArrayList<>();
             e.printStackTrace();
            return currencies;
        }
    }

    public void addCurrency(Currency currency){
        currencyDao.addCurrency(currency);
    }

    public double getExchangeRate(String abbreviation)throws SQLException {
            return currencyDao.getExchangeRate(abbreviation);
    }

}
