import java.util.*;

public class Anlage
{
    private Map<Prozess,Integer> diePZ;

    public Anlage(Map<Prozess,Integer> diePZ)
    {
        this.diePZ = diePZ;
    }

    public Map<Prozess,Integer> getProzesszeiten()
    {
        return this.diePZ;
    }
}
