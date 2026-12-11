import java.util.ArrayList;
import java.util.List;

public class Customer {
    double balance;
    String name;
    List<Product> products = new ArrayList<>();

    public Customer(String name, double balance){
        this.name = name;
        this.balance = balance;
    }

    Product findItem(Product product){
        for (Product owned : products){
            if (owned.isSameProduct(product)) return owned;
        }
        return null;
    }

    public String toString(){
        return name;
    }
}
