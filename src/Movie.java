public class Movie {
    private int availableseats=5;

    public synchronized  boolean bookticket(String user)
    {
        if(availableseats>0)
        {
            System.out.println(user+"Booked seat Successfully.Available seats left:  "+(availableseats-1));
            availableseats--;
            return true;


        }
        else
        {
            return false;
        }
    }

}
