// A quantity of one product. The same class is used for a factory's output,
// a market's stock (where price is the retail price) and a customer's purchases.
public class Product {
    String name;
    int amount;
    double price;
    Factory factory;

    public Product(String name, int amount, double price, Factory factory){
        this.name = name;
        this.amount = amount;
        this.price = price;
        this.factory = factory;
    }

    boolean isSameProduct(Product other){
        return name.equals(other.name) && factory == other.factory;
    }

    public String toString(){
        return name + " (" + factory.name + ")";
    }
}
