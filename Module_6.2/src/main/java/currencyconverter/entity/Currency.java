package currencyconverter.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Currency {
    @Id
    private String abbreviation;
    private String name;
    @Column(name = "rate")
    private double exchangeRate;
    public Currency(String abbreviation, String name, double exchangeRate){
        this.abbreviation = abbreviation;
        this.name = name;
        this.exchangeRate = exchangeRate;

    }
    public Currency(){

    }

    public String getAbbreviation(){
        return abbreviation;
    }

    public String getName(){
        return name;
    }

    public double getExchangeRate(){
        return exchangeRate;
    }

    public void setAbbreviation(String abbreviation){
        this.abbreviation = abbreviation;
    }

    public void setName(String name){
        this.name = name;
    }
    public void setExchangeRate(double exchangeRate){
        this.exchangeRate = exchangeRate;
    }

    @Override
    public String toString(){
        return getAbbreviation() + "-" + getName();
    }
}
