import java.util.*;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;




public class Exam
{
    private Map<String, Integer> points;
    
    public Exam(Map<String, Integer> points){
        if(points == null){
        this.points = new HashMap<>();
    }else{
        this.points = new HashMap<>(points);
    }
    }
    
    //Method creates and returns a list of Student IDs
    public List<String> getStudSort(){
        //Handling null case
        if(points == null || points.isEmpty()){
            return new ArrayList<>();
        }
        //convert map entry into list
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(points.entrySet());
        
        //Sort score bt ascending, then Stud Id by ascending...
        entries.sort(Comparator.comparing(Map.Entry<String, Integer>::getValue).thenComparing(Map.Entry::getKey));
        
        //Extract and return the ordered Stud IDs sorted
        List<String> sortedStudIDs = new ArrayList<>();
        for(Map.Entry<String, Integer> entry : entries){
            sortedStudIDs.add(entry.getKey());
        }
        
        return sortedStudIDs;
    }
}