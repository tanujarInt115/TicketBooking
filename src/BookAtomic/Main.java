package BookAtomic;

public class Main {
    public static void main(String[] args) {
        Seat s =new Seat();
        User u = new User("tanuj",s);
        u.start();
    }
}
