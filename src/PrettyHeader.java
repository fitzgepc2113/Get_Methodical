import java.util.Scanner;

public class PrettyHeader {
    public static void main(String[] args) {

       /* Scanner in = new Scanner(System.in);
        String headerBorder = "";
        menuText += "***                              Message Centered Here                              ***\n"; // The menu
        menuText += "**********************************************************\n";
        String menuChoice = ""; // use to get the user's menu choice
        String menuRegEx =  "[MmHhFfLlQq]";*/

        Scanner in = new Scanner(System.in);

        int userMessageLength = 0;
        int space1 = 0;
        int space2 = 0;

        String userMessage = SafeInput.getNonZeroLenString(in, "Enter your user message");
        userMessageLength = userMessage.length() + 6;
        System.out.println(userMessageLength);
        /*Need to write an iff statement for if Message length is odd, then use add +1 for space1*/
        if (userMessage.length() % 2 != 0) {
            space1 = (int) Math.ceil(((60 - userMessageLength) / 2)+1);
            space2 = (int) Math.floor((60 - userMessageLength) / 2);

        } else {
            space1 = (int) Math.ceil((60 - userMessageLength) / 2);
            space2 = (int) Math.floor((60 - userMessageLength) / 2);

        }

       /* space1 = (int) Math.ceil((60 - userMessageLength) / 2);
        space2 = (int) Math.floor((60 - userMessageLength) / 2);*/
        /*System.out.println("\nYour said your name is: " + userMessage);*/

        for (int col = 1; col <= 60; col++)
        {
            System.out.print("*");
        }
        System.out.println("");

        System.out.print("***");

        for (int col3 = 1; col3 <= space1; col3++)
        {
            System.out.print(" ");
        }

        System.out.print(userMessage);

        for (int col4 = 1; col4 <= space2; col4++)
        {
            System.out.print(" ");
        }

        System.out.print("***");
        System.out.println("");


        for (int col2 = 1; col2 <= 60; col2++)
        {
            System.out.print("*");
        }


    }


}
