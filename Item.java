public class Item
{
    private int id;
    private static int counter = 0;

    public Item()
    {
        counter++;
        this.id=counter;
    }

    public int getID()
    {
        return this.id;
    }
    
    public static void reset()
    {
        counter = 0;
    }
    
    @Override
    public int hashCode()
    {
        return this.id;
    }
    
    @Override
    public boolean equals(Object ob)
    {
        if(ob instanceof Item){
            Item it = (Item)ob;
            return it.id==this.id;}
        return false;
    }
}
