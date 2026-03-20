import java.util.Scanner;

public class CtoFTableDisplay {
    public static void main(String args[]) {

        Scanner in = new Scanner(System.in);

        double CtoF = getCtoF(in, "Enter any Celsius value");
        System.out.println("\nThe Temperature value you entered is: " + CtoF + " degrees Fahrenheit");

        System.out.println("");

        double c = -100;
        double f = 0;
        String trash7 = "";
        boolean done7 = false;

        for (c = -100; c <= 100; c++) {
            f = (c * 9 / 5) + 32;

            System.out.printf("C: " + c + " | F: " + f);
            System.out.println("");
        }

    }
    public static double getCtoF(Scanner pipe, String prompt)
    {
        double retValue8 = 0;
        String trash8 = "";
        boolean done8 = false;

        do
        {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble()) {
                retValue8 = pipe.nextDouble();
                pipe.nextLine();
                done8 = true;
            } else {
                trash8 = pipe.nextLine();
                System.out.println("You must enter a valid celsius temp value not: " + trash8);
            }
        }while (!done8);

        return (retValue8 * 9/5) + 32;

    }
}

    /*public static double getCelsiusTable (Scanner pipe, String prompt){

    double c = -100;
    double f = 0;
    String trash7 = "";
    boolean done7 = false;



        for ( c = -100; c <= 100; c++)
        {
            f = (c * 9/5) + 32;

            System.out.printf("C: " + c + "| F: " + f);
            System.out.println("");
        }

    }

}*/

