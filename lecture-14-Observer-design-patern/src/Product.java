import java.util.ArrayList;
import java.util.List;

public class Product {

    String name;
    int stock;


    List<StockObserver> observers= new ArrayList<>();


    public Product(String name, int stock) {
        this.name = name;
        this.stock = stock;
    }


    public String getName() {
        return name;
    }


    public int getStock() {
        return stock;
    }


    public void subscribe(StockObserver observer){
        observers.add(observer);
    }


    public void unsubscribe(StockObserver observer){
        observers.remove(observer);
    }


    public void sendNotification(){
        for(StockObserver observer:observers){
            observer.update(this);
        }
    }


    public void addStock(int newStock){
        int oldStock= stock;
        stock=newStock;

        if(newStock>0 && oldStock == 0){
        sendNotification();
        }
    }

}
