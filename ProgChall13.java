import java.util.Scanner;
/**
 * ProgChall13 does the following:
 * 1) Prompts the user to input a number greater than 2 to test if it is prime.
 * 2) Main method calls the method "testForPrime" which determines if the entered int is prime.
 * 3) testForPrime method returns a true or false boolean value depending if the int is prime to the main.
 * 4) Main method prints if the int is prime or not and then prompts the user to enter another number.
 * 
 * @author Luke Piedrahita
 * @version v1.2
 * @since 10/3/2025
 */

public class ProgChall13
{
    /**
     * Creates a scanner object and uses a do while loop to run the testForPrime method, printing out if the user's inputted number is prime or not.
     */
    public static void main(String[] args)
    {
        int test;
        String option = "yes";
        Scanner keyboard = new Scanner(System.in);
        
        do
        {
            System.out.print("Enter a whole number>2 (ie 19) to test if prime: ");
            test = keyboard.nextInt();
            
            if (testForPrime(test))
            {
                System.out.println(test + " is prime");
            }
            else
            {
                System.out.println(test + " is not prime.");
            }
            
            System.out.print("Enter yes to test another number, no to quit. ");
            option = keyboard.next();
        } while(option.equals("yes"));
    }
    /**
     * Creates a boolean variables that holds if the number is prime of not.
     * Uses a for loop to test if the give number is prime or not, returning the boolean variable back to the main method.
     * @param test The integer value that the method is testing on it's ability to be prime or not.
     * @return The boolean value that determines if the test number is prime or not.
     */
    public static boolean testForPrime(int test)
    {   
        boolean prime = true;
        
        for (int count = 2; count <= test - 1; count++)
        {
            if (test % count == 0)
            {
                prime = false;
                return prime;
            }
        }
        return prime;
    }
}