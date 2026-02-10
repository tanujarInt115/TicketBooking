package BookAtomic;

public class User extends Thread{
    private String username;
    private Seat s;
    public User(String name,Seat s)
    {
        this.username=username;
        this.s=s;
    }
    public void run()
    {
        s.Book();
    }

}
