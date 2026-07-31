import java.util.ArrayList;
import java.util.List;

public class OrderService {

    List<Item> items;

    public OrderService(List<Item>items){
        this.items=items;
    }

    public boolean checkPossible(Warehouse wr){
        Inventory inv=wr.getInvObj();
        for(Item item: items){
            List<Item>itm= inv.items.getOrDefault(item,new ArrayList<>());
            if(itm.size()<0){
                //updateInv
                return false;

            }
        }
        return true;
    }

    public void pay(List<Item>items,String way){

        if(way.equals(paying.CARD)){
            PricingStrategy sty=new CardPaying();
            sty.getPrice(items);
        }
        else {

        }
    }


}
