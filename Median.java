import java.util.Arrays;

public class Median
{
    public int getMittleresElement(int[] a){
        //Make a copy of the array to avoid modifying the original array
        
        int[] copy = Arrays.copyOf(a, a.length);
        
        //Sort the clone array
        
        Arrays.sort(copy);
        
        //Return the middle element
        
        int middleIndex = copy.length / 2;
        
        return copy[middleIndex];
    }
}