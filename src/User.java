public class User extends  Thread{
    private String name;
    private Movie hall;
    public User(String name,Movie m)
    {
        this.name=name;
        this.hall=m;
    }
    public String getname()
    {
        return  name;
    }
    public  void run()
    {
        hall.bookticket(getname());
    }
}
