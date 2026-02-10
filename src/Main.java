import semaphores.*;
import java.util.*;
public class Main {
    public static void main(String[] args) {
     ;

        List<String> drivers = new ArrayList<>();
        drivers.add("D1");
        drivers.add("D2");
        drivers.add("D3");
        Drivepool p=new Drivepool(drivers);
        for(int i=1;i<8;i++){
            new BookingService("USER-"+i,p).start();
        }


    }
}