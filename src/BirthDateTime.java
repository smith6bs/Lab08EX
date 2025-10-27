import java.util.Scanner;

public class BirthDateTime {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int year  = getRangedInt(in, "Enter birth year ", 1950, 2015);
        int month = getRangedInt(in, "Enter birth month ", 1, 12);

        // Figure out valid day range based on month (3 groups) consider Feb and 30 day vice 31 day months
        int dayLo = 1;
        int dayHi;

        switch (month) {
            case 2: // February
                dayHi = 29;
                break;
            case 4: // April
            case 6: // June
            case 9: // September
            case 11: // November
                dayHi = 30;
                break;
            default: // 31-day months: Jan, Mar, May, Jul, Aug, Oct, Dec
                dayHi = 31;
                break;
        }

        int day    = getRangedInt(in, "Enter birth day ", dayLo, dayHi);
        int hour   = getRangedInt(in, "Enter birth hour (1-24) ", 1, 24);
        int minute = getRangedInt(in, "Enter birth minute (1-59) ", 1, 59);

        System.out.println("\nYou entered:");
        System.out.println("Date: " + year + "-" + String.format("%02d", month) + "-" + String.format("%02d", day));
        System.out.println("Time: " + String.format("%02d", hour) + ":" + String.format("%02d", minute));
    }

    // Provided: ranged integer input with validation
    public static int getRangedInt(Scanner pipe, String prompt, int lo, int hi)
    {
        int result = 0;
        boolean done = false;
        String trash = "";
        do
        {
            System.out.print(prompt + "[" + lo + " - " + hi + "]: ");
            if(pipe.hasNextInt())
            {
                result = pipe.nextInt();
                pipe.nextLine(); // clear input buffer
                if(result >= lo && result <= hi)
                {
                    done = true;
                }
                else
                {
                    System.out.println("You must enter a value in range [" + lo + " - " + hi + "]: " + result);
                }
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("You must enter an int [" + lo + " - " + hi + "]: " + trash);
            }

        }while(!done);

        return result;
    }
}
