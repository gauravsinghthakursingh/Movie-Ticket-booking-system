
public class Main {
    public static void main(String[] args) {

        // Declare and initialize variables
        String firstName = "Sandy";
        String lastName = "Jones";
        String movieTitle = "The Source Code";
        int numberOfTickets = 8;
        double pricePerTicket = 10.57;

        // Calculate total ticket price
        double totalPrice = numberOfTickets * pricePerTicket;

        // Generate username
        String username = (firstName + lastName).toLowerCase();

        // Convert movie title to uppercase
        String movieName = movieTitle.toUpperCase();

        // Display booking confirmation
        System.out.println("Congratulations!! You have successfully booked the tickets\n\n"
                + "Username: " + username + "\n"
                + "Movie: " + movieName + "\n"
                + "Number of Tickets: " + numberOfTickets + "\n"
                + "Price per ticket: $" + pricePerTicket + "\n"
                + "Total price of " + numberOfTickets + " tickets: " + String.format("%.2f", totalPrice)
                + "\n\nThank you for choosing us for booking your movie tickets\n\n"
                + "Enjoy your movie!!!");
    }
}
