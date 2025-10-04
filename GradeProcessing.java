import java.util.Scanner;
import java.io.*; 
/**
 * GradeProcessing does the following.
 * 1) Main method calls the getInFile method to get the name of the input file and tests if the file is vaild.
 * 2) Main method calls the getOutFile method to get the name of the ouptut file which will store the grade information.
 * 3) Uses a processFile method to create a printwriter for the output and if statements to calculate number of each grade.
 * 4) Prints the grade information to a new file under the user's inputted output name.
 * 
 * @author Luke Piedrahita
 * @version v1.4
 * @since 10/3/2025
 */

public class GradeProcessing
{
    /**
     * Creates string to hold input and output file names.
     * Calls the methods to get the input and output names.
     * Calls the process file method with the names of the two files as its parameters.
     */
    public static void main(String[] args) throws IOException
    {
        String inputFile, outputFile;
        
        inputFile = getInFile();
        outputFile = getOutFile();
        
        processFile(inputFile, outputFile);
    }
    /**
     * Prompts the user to enter an input file.
     * Program tests if the file exists.
     * @return The input file name.
     */
    public static String getInFile()
    {
        String inFile;
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Enter the name of the input file (ie input.txt): ");
        inFile = keyboard.next();
        
        File inputFile = new File(inFile);
        
        while (!inputFile.exists())
        {
            System.out.println("The file " + inFile + "cannot be found.\n");
            System.out.print("Enter the name of a new input file (ie input.txt): ");
            inFile = keyboard.next();
            inputFile = new File(inFile);
        }
        
        return inFile;
    }
    /**
     * Prompts the user to enter an output file.
     * @return The outputfile name.
     */
    public static String getOutFile()
    {
        String outFile;
        
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Enter the name of the output file (ie output.txt): ");
        outFile = keyboard.next();
        
        return outFile;
    }
    /**
     * Creates int and double variables to hold grade data.
     * Program creates printWriter and scanner to read and write information to the input and output files.
     * Uses while and if statements to determine avg grade and amount for each letter.
     * @param inFile The string name of the input file.
     * @param outFile The string name of the output file.
     */
    public static void processFile(String inFile, String outFile) throws IOException
    {
        int total, counter, numAs, numBs, numCs, numDs, numFs, min, max, setNumber, grade;
        double avg;
        
        setNumber = 1;
        File file = new File(inFile);
        Scanner iFile = new Scanner(file);
        
        PrintWriter outputFile = new PrintWriter(outFile);
        
        while(iFile.hasNextInt())
        {
            total = 0;
            counter = 0;
            numAs = 0;
            numBs = 0;
            numCs = 0;
            numDs = 0;
            numFs = 0;
            avg = 0.0;
            
            grade = iFile.nextInt();
            
            min = grade;
            max = grade;
            
            while(grade != -1)
            {
                counter++;
                total += grade;
                    
                if (grade > max)
                {
                   max = grade;
                }
                if (grade < min)
                {
                    min = grade;
                }
                if (grade >= 90)
                {
                    numAs++;
                }
                else if (grade >= 80)
                {
                    numBs++;
                }
                else if (grade >= 70)
                {
                    numCs++;
                }
                else if (grade >= 60)
                {
                    numDs++;
                }
                else
                {
                    numFs++;
                }
                if(iFile.hasNextInt())
                {
                    grade = iFile.nextInt();
                }
                else
                {
                    grade = -1;
                }
            }
        
            avg = (double) total / counter;
            
            if (counter < 1)
            {
                outputFile.println("\nSet " + setNumber + " of grades calculated");
                outputFile.println("No grades to average");
            }
            else
            {
                outputFile.println("\nSet " + setNumber + " of grades calculated");
                outputFile.println("Number of A’s: " + numAs);
                outputFile.println("Number of B’s: " + numBs);
                outputFile.println("Number of C’s: " + numCs);
                outputFile.println("Number of D’s: " + numDs);
                outputFile.println("Number of F’s: " + numFs);
                outputFile.println("The high score was: " + max);
                outputFile.println("The low score was: " + min);
                outputFile.printf("The avg score was: %.1f\n", avg);
            } 
            setNumber++;
        }
        System.out.println("Grade processing completed\n" + "You can retrieve the output file at, "
                           + outFile);
        iFile.close();
        outputFile.close();
    }
}