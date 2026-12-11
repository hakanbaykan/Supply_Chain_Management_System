public class Design {
    String name, byname;
    double cost, bycost;
    int byamount, inamount;
    Producer producer;

    public Design(String name, String byname, double cost, double bycost, int byamount, Producer producer, int inamount){
        this.name = name;
        this.byname = byname;
        this.cost = cost;
        this.bycost = bycost;
        this.byamount = byamount;
        this.producer = producer;
        this.inamount = inamount;
    }

    public String toString(){
        return name;
    }
}
