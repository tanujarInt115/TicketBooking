package BookSync;

public class User  extends Thread{
    private String username;
    private Book b;
    private int seat;
    private String action;
    public User(String username,Book b,int seat,String action)
    {
        this.username=username;
        this.b=b;
        this.seat=seat;
        this.action=action;

    }
    public void run()
    {
       switch(action)
       {
           case "check":
               b.check(username);
               break;
           case "book":
               b.bookseat(username,seat);
               break;
           case "cancel":
               b.cancelseats(username,seat);
               break;
       }

    }
}
