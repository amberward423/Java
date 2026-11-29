package currencyconverter;


public class CurrencyConverter {


            public double convert(double amount, double fromRate, double toRate ) {
            double newRate = amount / fromRate;
            double convertedAmount = newRate * toRate;
            return convertedAmount;
            }

        }


