import java.util.UUID;

public class Warehouse {
    String id;
    Inventory invObj;

    public Warehouse(Inventory invObj){
        this.id= UUID.randomUUID().toString();
        this.invObj=invObj;
    }

    public Inventory getInvObj(){
        return invObj;
    }
}
