
/**
 * This is a Project developed by VEDANG200814(Vedang Chakraborty)
 * 
 * This is a program to print the calendar of a year both month-wise and the entire year as per the user's choice
 * The program is divided into multiple functions for a more modular approach and also for resuability and better understanding
 * The program gives a console based output
 * An app based output will  be given once the program is developed(in progress)
 * Any contribution in the development of the app is welcome
 * 
 * VEDANG200814(Vedang Chakraborty)
 */
import java.util.*;

public class Calendar {
    // Global Scanner object
    static Scanner sc = new Scanner(System.in);
    // Global array containing the names of the month
    static String month_names[] = { "JANUARY", "FEBRUARY", "MARCH", "APRIL", "MAY", "JUNE", "JULY", "AUGUST", "SEPTEMBER",
            "OCTOBER", "NOVEMBER", "DECEMBER" };
    // Global variables for year, month number, and start day
    static int y, i, l;

    // Takes input of the year and the month number(input of 13 is for printing the entire year's calendar)
    void input() {
        try{
            System.out.println("Enter the year");
            y = sc.nextInt();
            System.out.println("Enter the month number\nEnter \'13\' to print entire year");
            i = sc.nextInt();
        }
        catch (InputMismatchException e){
            System.out.println("Wrong Input!");
            input();
        }
        catch (Exception e){
            System.out.println("Error: "+e);
            input();
        }
    }

    // This function is used to determine the start day of the year w.r.t. a reference year which is 1900 in this case
    void start(int y) {
        // mm is used to calculate the no. of days passed
        int mm = 0;
        // This loop calculates the no. of days passed
        for (int h = 1900; h < y; h++) {
            // h is used to determine the year, whether it is a leap year or not and add the no. of days accordingly
            if ((h % 4 == 0 && h % 100 != 0) || (h % 400 == 0))// Determines if the year is a leap year or not
                mm += 2;// Adds 366 days to mm
            else
                mm += 1;// Adds 365 days to mm
        }
        l = (mm+1);// Determines the start day
    }

    // This fucntion determines the no. of days of a month based on the whether the year is a leap year or not
    int leap(int mn) {
        int b;
        if ((mn <= 7 && mn % 2 == 1) || (mn >= 8 && mn % 2 == 0))// This conditon checks the month whether it has 31 days
            b = 31;
        else if (((y % 4 == 0 && y % 100 != 0) || (y % 400 == 0)) && mn == 2)// This condition checks if the year is leap year and assigns 29 days to February
            b = 29;
        else if (mn == 2)// If year is not a leap year then number of days in february is 28
            b = 28;
        else// When no condition is satisfied the month is assigned 30 days
            b = 30;
        return b;
    }

    // This function is used to print the month-wise calendar
    void month() {
        int j, k;// Local variables for iteration
        System.out.println(month_names[i - 1]);// Prints the month name
        System.out.println("S\tM\tT\tW\tT\tF\tS");// Prints the days
        for (int i = 1; i < this.i; i++)// Determines and calculates the required month's start date
            l += leap(i);
        l = l % 7 + 1;// Calculates the required month's start date
        for (k = 1; k < l; k++)// Prints the gaps at the start if any
            System.out.print(" \t");
        for (j = 1; j <= leap(i); j++, k++) {// Prints the dates
            System.out.print(j + "\t");
            l++;// Counts the day no. of the week
            if (l == 8 || k % 7 == 0) {// Goes to next line if 7 days of the week is fulfilled
                System.out.println();
                l = 1;
            }
        }

    }

    // This function is used to print the entire year's claendar
    void year() {
        int k, j;// Local variables for iteration
        l = l % 7 + 1;// Calculates the required month's start date
        for (int i = 1; i <= 12; i++) {// Iterates through the entire year month-wise to print the month
            System.out.println(month_names[i - 1] + ": ");// Prints the month name
            System.out.println("S\tM\tT\tW\tT\tF\tS");// Prints the days
            for (k = 1; k < l; k++)// Prints the gaps at the start if any
                System.out.print(" \t");
            for (j = 1; j <= leap(i); j++, k++) {// Prints the dates
                System.out.print(j + "\t");
                l++;// Counts the day no. of the week
                if (l == 8 || k % 7 == 0) {
                    {// Goes to next line if 7 days of the week is fulfilled
                        System.out.println();
                        l = 1;
                    }
                }
            }
            System.out.println();// Goes to the next line if the printing of the entire month is finished
        }
    }

    // This is the main function used to excute the code
    public static void main(String[] args) {
        Calendar ob = new Calendar();// This the class object creation used for calling the functions
        ob.input();// The void input() function is called to take the input of the values
        ob.start(y);// The void start(int y) function is called to determine the start day

        if (i == 13) {// This condition determines whether the user wants the entire year's calendar or not
            ob.year();// This fuction is called to print the entire year's calendar
        } else {
            ob.month();// This function is called to print the specific month's calendar
        }
    }
}