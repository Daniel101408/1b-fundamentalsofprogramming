
import java.util.Arrays; // Ini-import ang Arrays class upang magamit ang deepToString() method.

public class array { // Gumagawa ng class na pinangalanang CinemaSeats.

    public static void main(String[] args) { // Main method kung saan magsisimula ang pagpapatakbo ng program.

        // Gumagawa at nag-i-initialize ng 2D String array na may 2 rows at 3 columns.
        String[][] seats = {
                {"Alice", "Bob", "Charlie"}, // Unang row: pangalan ng mga nakaupo sa unang hanay.
                {"David", "Emma", "Frank"}   // Ikalawang row: pangalan ng mga nakaupo sa ikalawang hanay.
        };

        // Kinukuha at ipinapakita ang pangalan sa second row at third column.
        System.out.println("Person in second row, third column: " + seats[1][2]);

        // Pinapalitan ang pangalan ni Bob ng "Vacant" sa unang row at ikalawang column.
        seats[0][1] = "Vacant";

        // Ipinapakita ang buong seating arrangement sa isang linya gamit ang deepToString().
        System.out.println("Updated seating arrangement: " + Arrays.deepToString(seats));

    } // Dito nagtatapos ang main method.

} // Dito nagtatapos ang CinemaSeats class.
