import java.util.Collection;
import java.util.Map;
import java.util.HashMap;


public class Lieferung
{
    private Collection<Item> items;
    private Map<Item, Integer> deliveryList;
    
    public Lieferung(Collection<Item> items, Map<Item, Integer> deliveryList){
        this.items = items;
        this.deliveryList = deliveryList;
    }
    
    //Check if delivery is complete
    public boolean istVollstaendig(){
        if(deliveryList == null || deliveryList.isEmpty()){
            return true;
        }
        
        if(items == null){
            return deliveryList.isEmpty(); //No items
        }
        //Count how many of each item we actually have
        Map<Item, Integer> actualCounts = new HashMap<>();
        for(Item item : items){
            if(item != null){
                actualCounts.put(item, actualCounts.getOrDefault(item, 0) + 1);
            }
        }
        //check if we have enough
        for(Map.Entry<Item, Integer> entry : deliveryList.entrySet()){
            Item requiredItem = entry.getKey();
            Integer requiredQuantity = entry.getValue();
            
            //Skip if required quantity is null
            if(requiredQuantity == null || requiredQuantity <= 0){
                continue;
            }
            //Get Actual quantity
            int actualQuantity = actualCounts.getOrDefault(requiredItem, 0);
            
            //Check if we have enough
            if(actualQuantity < requiredQuantity){
                return false;
            }
        }
        //All requirement satisfied
        return true;
    }
}