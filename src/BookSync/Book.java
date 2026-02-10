package BookSync;

import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Book {

    public int availableseat = 5;

 private final ReadWriteLock L=new ReentrantReadWriteLock();
    public   synchronized void check(String username)
    {

            System.out.println(username+" is checking ,Available seats are " + availableseat);



    }
    public void bookseat(String user,int seat)
    {
        while(availableseat<seat)
        {
            try{
                wait();
                System.out.println(user+"is waiting ");
            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
        }
        availableseat=availableseat-seat;
        System.out.println(user+" has booked seats " +seat+" successfully ");
    }
    public synchronized void cancelseats(String user,int seat)
    {
        availableseat=availableseat+seat;
        notify();
    }

}

