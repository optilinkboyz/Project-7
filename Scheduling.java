import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class Scheduling
{
    public static Map<Integer, Prozess> getScheduling(Anlage facility, List<Prozess> processes){
        if(facility == null || processes == null || processes.isEmpty()){
            return new HashMap<>();
        }
        
        Map<Prozess, Integer> prozesszeiten = facility.getProzesszeiten();
        
        if(prozesszeiten == null){
            return null;
        }
        
        Map<Integer, Prozess> scheduling = new HashMap<>();
        
        int currentTime = 0;
        
        //Schedule each process in time
        for(Prozess process : processes){
            if(!prozesszeiten.containsKey(process)){
                //Cannot handle this process...
                return null;
            }
            
            //get duration of this process
            Integer duration = prozesszeiten.get(process);
            
            if(duration == null || duration < 0){
                return null;
            }
            
            scheduling.put(currentTime, process);
            
            //Update currentTime
            currentTime += duration;
            
        }
        return scheduling;
    }  
}