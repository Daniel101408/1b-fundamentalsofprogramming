public class array1 { // Gumagawa ng class na pinangalanang TemperatureTracker.
        public static void main(String[] args) { // Main method kung saan magsisimula ang program.

            double[] temperatures = new double[5]; // Gumagawa ng 1D double array na may limang slots.

            temperatures[0] = 35.5; // Itinatakda ang temperature ng Day 1 sa 35.5°C.
            temperatures[1] = 36.0; // Itinatakda ang temperature ng Day 2 sa 36.0°C.
            temperatures[2] = 35.8; // Itinatakda ang temperature ng Day 3 sa 35.8°C.
            temperatures[3] = 37.2; // Itinatakda ang temperature ng Day 4 sa 37.2°C.
            temperatures[4] = 38.0; // Itinatakda ang temperature ng Day 5 sa 38.0°C.

            System.out.println("Temperatures for 5 days:"); // Nagpapakita ng heading.

            for (int i = 0; i < temperatures.length; i++) { // Uulitin ang loop para maipakita ang lahat ng temperature.
                System.out.println("Day " + (i + 1) + ": " + temperatures[i] + "°C"); // Ipinapakita ang araw at temperature nito.
            } // Dito nagtatapos ang for loop.

            temperatures[2] = 36.0; // Ina-update ang temperature ng Day 3 mula 35.8°C papuntang 36.0°C.

            System.out.println("Updated temperature for Day 3: " + temperatures[2] + "°C"); // Ipinapakita ang updated temperature ng Day 3.

        } // Dito nagtatapos ang main method.

    } // Dito nagtatapos ang TemperatureTracker class.

