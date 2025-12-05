import java.util.Set;

public class Paket
{
    private Set<Item> dieItems;
    private int nr;

    public Paket(Set<Item> dieItems, int nr)
    {
        this.dieItems = dieItems;
        this.nr = nr;
    }

    public Set<Item> getItems()
    {
        return this.dieItems;
    }
    
    public int getNr()
    {
        return this.nr;
    }
}
