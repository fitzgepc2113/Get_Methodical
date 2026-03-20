import java.util.Scanner;

public class Reggie {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String socialNumber = "";
        socialNumber = SafeInput.getRegExString(in, "Enter your SSN", "^\\d{3}-\\d{2}-\\d{4}$");

        System.out.println("\n Your SSN is: " + socialNumber);

        String mNumber = "";
        mNumber = SafeInput.getRegExString(in, "Enter your mNumber", "^(M|m)\\d{5}$");

        System.out.println("\n Your mNumber is: " + mNumber);

        String menuChoice = "";
        menuChoice = SafeInput.getRegExString(in, "Enter your menu choice [O - Open | S - Save | V -View | Q - Quit]", "^[OoSsVvQq]$");

        System.out.println("\n Your menu choice is: " + menuChoice);

    }


}
