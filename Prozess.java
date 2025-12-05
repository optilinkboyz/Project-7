
public class Prozess
{
    private String bez;
    
    public Prozess(String b)
    {
        this.bez = b;
    }
    
    public boolean equals(Object ob)
    {
        if(ob instanceof Prozess){
            Prozess p = (Prozess)ob;
            return p.bez.equals(this.bez);
        }
        
        return false;
    }
    
    public int hashCode()
    {
        return this.bez.hashCode();
    }
}
