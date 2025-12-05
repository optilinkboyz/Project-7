import java.util.ArrayList;

public class Zustellung
{
    private static ArrayList<Paket> versandt = new ArrayList<>();;

    public static void sende(Paket p)
    {
        versandt.add(p);
    }

    public static ArrayList<Paket> versandt()
    {
        return versandt;
    }
    
    public static void reset()
    {
        versandt.clear();
    }
}
