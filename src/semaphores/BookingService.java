package semaphores;

public class BookingService extends Thread {
    private String name;
    private Drivepool d;
    public BookingService(String name,Drivepool p)
    {
        this.name=name;
        this.d=p;
    }
    public String getname()
    {
        return name;
    }
    public void run()
    {
        try {
            String driver=d.requestdriver(getname());
            Thread.sleep(500);
            d.releasedriver(getname(),driver);
        }
        catch (Exception e) {
            System.out.println(e);
        }



    }

}
