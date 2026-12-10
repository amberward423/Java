import java.util.ArrayList;

public class ShoppingCart {
    ArrayList<String> items = new ArrayList<String>();
    ArrayList<Double> costs = new ArrayList<Double>();


    public void addItem(String item, double cost){
        items.add(item);
        costs.add(cost);
    }
    public int getItemCount(){

        return items.size();

    }
    public void removeItem(String item){
       int index =  items.indexOf(item);
        items.remove(index);
        costs.remove(index);

    }

    public double calculateTotal(){
        double total = 0.0;

        for(int i = 0; i < costs.size(); i++ ){
            total += costs.get(i);
        }
        return total;
    }
}
