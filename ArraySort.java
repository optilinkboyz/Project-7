import java.util.*;

public class ArraySort
{
    public static void sortArray(double[][] array){
        //Handle edge cases
        if(array == null || array.length == 0){
            return;
        }
        //
        Arrays.sort(array, (row1, row2) -> {
            int len = Math.min(row1.length, row2.length);
            
            //Compare element by element
            for(int i = 0; i < len; i++){
                if(row1[i] < row2[i]) return -1;
                if(row1[i] > row2[i]) return 1;
            }
            
            return Integer.compare(row1.length, row2.length);
        });
    }
}