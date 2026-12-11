public class Byproduct {
    String name;
    int amount;
    double cost;

    public Byproduct(String name, int amount, double cost){
        this.name = name;
        this.amount = amount;
        this.cost = cost;
    }

    public String toString(){
        return name;
    }
}
