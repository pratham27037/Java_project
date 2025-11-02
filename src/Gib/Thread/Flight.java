package Gib.Thread;

import java.util.ArrayList;
import java.util.List;

class Flight {

    private final List<Integer> seats;

    public Flight(List<Integer> seats) {
        this.seats = new ArrayList<>(seats); // Mutable list
    }

    public synchronized Integer bookSeat(String gender) {
        int startIndex = "male".equalsIgnoreCase(gender) ? 0 : 1;

        for (int i = startIndex; i < seats.size(); i += 2) {
            Integer seat = seats.get(i);
            if (seat != null) {
                seats.set(i, null); // Mark seat as booked
                System.out.println(gender + " booked seat: " + seat);
                return seat;
            }
        }
        // No seats available for this gender
        return null;
    }


    static class Bookseat extends Thread {

        private final String gender;
        private final Flight flight;

        public Bookseat(String gender, Flight flight) {
            this.gender = gender;
            this.flight = flight;
        }

        @Override
        public void run() {
            while (true) {
                Integer seat = flight.bookSeat(gender);
                if (seat == null) {
                    // No more seats for this gender, stop thread
                    break;
                }
                try {
                    Thread.sleep(100); // simulate some delay
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }


        public static void main(String[] args) {
            List<Integer> seats = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
            Flight flight = new Flight(seats);

            Bookseat male = new Bookseat("male", flight);
            Bookseat female = new Bookseat("female", flight);

            male.start();
            female.start();
        }

}