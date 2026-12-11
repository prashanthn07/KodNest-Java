package practice;

public class Movie {
    String movieName;
    String coustomerName;
    int NumberofTickets;
    double ticketPrice;

    void calculateTotalBill() {
      double totalBill = ticketPrice * NumberofTickets;

      System.out.println("Ticket Price");
      System.out.println();
      System.out.println("Movie Name: " + movieName);
      System.out.println("Coustomer Name: " + coustomerName);
      System.out.println("Number of Tickets: " + NumberofTickets);
      System.out.println("Ticket Price: " + ticketPrice);
      System.out.println("Total Bill: " + totalBill);
    }

    public static void main(String[] args) {
     Movie m1 = new Movie();
     m1.movieName = "Kd";
     m1.coustomerName = "Prashu";
     m1.NumberofTickets = 5;
     m1.ticketPrice = 250;

     m1.calculateTotalBill();
    }
}
