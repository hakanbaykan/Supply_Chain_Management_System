public class Producer {
    String name;
    double fund;
    int stock;
    double sellingPrice;
    int capacity;
    double cost;

    public Producer(String name, double fund, double sellingPrice, int capacity, int stock, double cost){
        this.name = name;
        this.fund = fund;
        this.sellingPrice = sellingPrice;
        this.capacity = capacity;
        this.stock = stock;
        this.cost = cost;
    }

    public String toString() {
        return name;
    }
}
