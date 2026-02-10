package BookSync;

public class Main {
    public static void main(String[] args) {
        Book b=new Book();
        User u=new User("tanuj",b,0,"check");
        User u1=new User("nagu",b,1,"book");
        User u2=new User("arrise",b,2,"book");
        User u3=new User("arin",b,1,"cancel");
        u.start();
        u1.start();
        u2.start();
        u3.start();

    }



}
