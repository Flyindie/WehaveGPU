package BackRoom;


public class Product {
    private final String name;
    private final Double price;
    
    Product(String name, Double price){
        this.name = name;
        this.price = price;
    }
    
    public String getName(){
        return name;
    }
    
    public Double getPrice(){
        return price;
    }
}
