package BookWaitlist;

public class Seat {
    //i have to create a waiting list;
    public int availableseat=4;
    public synchronized void book()
    {
        while(true)
        {
            if(availableseat==0)
            {
                try{
                    wait();
                }
                catch (Exception e)
                {
                    e.printStackTrace();
                }
            }
            else
            {
                availableseat--;
                System.out.println("Seat booked");
            }
        }
    }

}
