import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;


public class Verpacken
{
    public static Map<Item, Integer> verpacke(List<Item> items, List<Integer> packingList){
        //Result map: Item -> package number
        
        Map<Item, Integer> result = new HashMap<>();
        
        int position = 0;
        
        int packageNumber = 1;
        
        //process each entry in the packing list
        for(int count : packingList){
            //Create a set for items in this package
            Set<Item> packageItems = new HashSet<>();
            
            //Get the next count item
            for(int i = 0; i < count; i++){
                Item item = items.get(position + i);
                packageItems.add(item);
                
                //Add to result map: this item goes in current package
                result.put(item, packageNumber);
            }
            
            //Create and send the package
            Paket paket = new Paket(packageItems, packageNumber);
            Zustellung.sende(paket);
            
            //Move position forward
            position += count;
            
            //Next package
            packageNumber++;
        }
        return result;
    }
}