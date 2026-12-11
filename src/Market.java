import java.util.ArrayList;
import java.util.List;

public class Market {
    String name;
    double balance;
    List<Product> stock = new ArrayList<>();

    public Market(String name, double balance){
        this.name = name;
        this.balance = balance;
    }

    Product findItem(Product product){
        for (Product item : stock){
            if (item.isSameProduct(product)) return item;
        }
        return null;
    }

    boolean hasStock(){
        for (Product item : stock){
            if (item.amount > 0) return true;
        }
        return false;
    }

    public String toString(){
        return name;
    }
}
