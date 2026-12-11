import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Factory {
    String name;
    double balance;
    int capacity;
    Map<Producer, Integer> rawMaterials = new LinkedHashMap<>();
    List<Design> designs = new ArrayList<>();
    List<Product> products = new ArrayList<>();
    List<Byproduct> byproducts = new ArrayList<>();

    public Factory(String name, double balance, int capacity){
        this.name = name;
        this.balance = balance;
        this.capacity = capacity;
    }

    int getRawStock(Producer producer){
        return rawMaterials.getOrDefault(producer, 0);
    }

    int getTotalRawStock(){
        int total = 0;
        for (int amount : rawMaterials.values()){
            total += amount;
        }
        return total;
    }

    void addRawMaterial(Producer producer, int amount){
        rawMaterials.merge(producer, amount, Integer::sum);
    }

    void removeRawMaterial(Producer producer, int amount){
        int left = getRawStock(producer) - amount;
        if (left > 0){
            rawMaterials.put(producer, left);
        } else {
            rawMaterials.remove(producer);
        }
    }

    Design findDesign(String name){
        for (Design design : designs){
            if (design.name.equals(name)) return design;
        }
        return null;
    }

    Product findProduct(String name){
        for (Product product : products){
            if (product.name.equals(name)) return product;
        }
        return null;
    }

    Byproduct findByproduct(String name){
        for (Byproduct byproduct : byproducts){
            if (byproduct.name.equals(name)) return byproduct;
        }
        return null;
    }

    public String toString(){
        return name;
    }
}
