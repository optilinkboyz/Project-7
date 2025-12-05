import java.util.Set;
import java.util.*;
import java.util.List;


public class Numbers
{
    public static boolean amongLargest(int number, Set<Integer> set, int k){
        //if the set has fewer than k elements, always return true
        if(set.size() < k){
            return true;
        }
        
        //Convert a to list and sort descending
        List<Integer> list = new ArrayList<>(set);
        list.sort(Collections.reverseOrder()); // Largest -> smallest
        
        //The k-th largest element is at index k-1
        
        int kthLargest = list.get(k - 1);
        
        return number >= kthLargest;
    }
    
    //Helper method
    
    
}