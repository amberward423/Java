package currencyconverter.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Transaction {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Currency sourceCurrency;

    @ManyToOne
    private Currency targetCurrency;

    private double amount;

    private double convertedAmount;

    public Transaction (Currency sourceCurrency, Currency targetCurrency, double amount, double convertedAmount){

        this.sourceCurrency = sourceCurrency;
        this.targetCurrency = targetCurrency;
        this.amount = amount;
        this.convertedAmount = convertedAmount;

    }

    public Long getId(){
        return id;
    }
    public Currency getSourceCurrency(){
        return sourceCurrency;
    }
    public Currency getTargetCurrency(){
        return targetCurrency;
    }
    public double getAmount(){
        return amount;
    }
    public double getConvertedAmount(){
        return convertedAmount;
    }

    public void setAmount(double amount){
        this.amount = amount;
    }

    public void setSourceCurrency(Currency sourceCurrency){
        this.sourceCurrency = sourceCurrency;
    }

    public void setTargetCurrency(Currency targetCurrency){
        this.targetCurrency = targetCurrency;
    }

    public void setConvertedAmount(double convertedAmount){
        this.convertedAmount = convertedAmount;
    }

    public Transaction(){

    }


}
