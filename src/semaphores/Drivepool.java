package semaphores;
import java.util.concurrent.Semaphore;
import java.util.*;
public class Drivepool {
    private final Semaphore availabledrivers;
    List<String> specific=new ArrayList<>();
    public Drivepool(List<String> drivers)
    {
        this.specific=new ArrayList<>(drivers);
      this.availabledrivers=new Semaphore(specific.size(),true);

    }
    public String  requestdriver(String Rider)throws InterruptedException
    {
        System.out.println(Rider+" is looking for drivers");
        availabledrivers.acquire();//permit the driver
        String driver;
        //only ine driver is given to sepcific rider
        synchronized (specific)
        {
            driver=specific.remove(0);
        }
        System.out.println(Rider+" got the "+driver);
        return  driver;
    }
    public void  releasedriver(String ridername,String driver)
    {

        synchronized (specific)
        {
             specific.add(driver);

        }
        System.out.println(ridername+"Finished ride with "+driver);
        specific.add(driver);
    }
}
