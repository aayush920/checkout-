import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory {
    Map<String, List<Item>> items;

    public Inventory(){
        items=new HashMap<>();
    }


    public void add(Item item){
       items.getOrDefault(item,new ArrayList<>());

    }

    public void reduce(Item item){

    }
}
