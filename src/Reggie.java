import java.util.Scanner;

public class Reggie {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Get SSN
        String ssn = getRegExString(in, "Enter your SSN (format ###-##-####)", "^\\d{3}-\\d{2}-\\d{4}$");
        System.out.println("Valid SSN entered: " + ssn);

        // Get UC Student M number
        String mNumber = getRegExString(in, "Enter your UC Student M number (M#####)", "^(M|m)\\d{5}$");
        System.out.println("Valid M number entered: " + mNumber);

        // Get menu choice
        String menuChoice = getRegExString(in, "Enter your menu choice (O=Open, S=Save, V=View, Q=Quit)", "^[OoSsVvQq]$");
        System.out.println("Valid menu choice entered: " + menuChoice);
    }

    // Provided: regex-based string validator
    public static String getRegExString(Scanner pipe, String prompt, String regExPattern)
    {
        String response = "";
        boolean gotAVal = false;

        do
        {
            System.out.print("\n" + prompt + ": ");
            response = pipe.nextLine();
            if (response.matches(regExPattern))
            {
                gotAVal = true;
            }
            else
            {
                System.out.println("\n" + response + " must match the pattern " + regExPattern);
                System.out.println("Try again!");
            }
        }while(!gotAVal);

        return response;
    }
}
