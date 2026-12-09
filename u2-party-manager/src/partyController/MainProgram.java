//Namn : Adnan Alahdab
//Datum: 2025-01-14
//Program: DT
package partyController;
import javax.swing.*;
import java.util.Scanner;

public class MainProgram
{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int maxNbrOfGuests; // Change this line later. Only using 10 as a default value to make compilations possible.
        /* Write code to read the number of guests to start with from the user by using one of
         - JOptionPane
         - Scanner and prompt
        */

            System.out.println("Please enter the maximum number of guests: ");
            while (!scanner.hasNextInt() || (maxNbrOfGuests = scanner.nextInt()) <= 0) {
            System.out.println("Please enter a valid number of guests (greater than 0): ");
            scanner.nextLine();
        }

        Controller controller = new Controller(maxNbrOfGuests);

    }
}
