import java.util.UUID;

public class Item {
    String name;
    double price;
    String id;
    String SKU;


    public Item(String name, double price, String id){
        this.name=name;
        this.price=price;
        id= UUID.randomUUID().toString();
    }
}
