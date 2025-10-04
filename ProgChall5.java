import java.util.Scanner;
/**
 * ProgChall5 does the following:
 * 1) Take a value of seconds from the user.
 * 2) Calls the getDistance method from within the main method.
 * 3) getDistance method uses the inputted number of seconds to calculate the distance how far an object would fall.
 * 4) getDistance method prints the results and returns to the main method.
 * 
 * @author Luke Piedrahita
 * @version v1.1
 * @since 10/3/2025
 */

public class ProgChall5
{
    public static final double ACCELERATION = 9.8;
    /**
     * Creates a scanner and prints a message for the user to provide a number of seconds.
     * Calls the getDistance method using the variable of seconds to store the user's input.
     */
    public static void main(String[] args)
    {
        int seconds;
        
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Please enter how many seconds to compute: ");
        seconds = keyboard.nextInt();
        
        getDistance(seconds);
    }
    /**
     * Creates a double for distance and integer for seconds.
     * Uses a for loop calculate each of the distance values and prints them alongside the number of seconds.
     * @param seconds The integer that holds the user's input number of seconds.
     */
    public static void getDistance(int seconds)
    {   
        double distance;
        int numOfSecs;
        System.out.println("\nTime(secs)\tDistance(m)\n=========\t=========");
        
        for (numOfSecs = 1; numOfSecs <= seconds; numOfSecs++)
        {
          distance = 0.5 * ACCELERATION * Math.pow(numOfSecs,2);
          System.out.print("\n" + numOfSecs + "\t\t");
          System.out.printf("%.1f", distance);
        }       
    }
}