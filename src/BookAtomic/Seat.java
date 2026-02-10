package BookAtomic;

import java.util.concurrent.atomic.AtomicInteger;

public class Seat {
    AtomicInteger s=new AtomicInteger(3);
    public void Book() {
        while (true) {
            int current = s.get();
            if (current == 0) {
                System.out.println("NO bookings");
                return;
            } else {
                s.compareAndSet(current, current - 1);
                System.out.println("Seat Booked");
                return;

            }
        }
    }
}
