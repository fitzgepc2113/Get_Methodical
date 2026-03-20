import java.util.Scanner;

public class GetUserName {
    public static void main(String[] args) {

       String userName = "";
        Scanner in = new Scanner(System.in);

        userName = SafeInput.getNonZeroLenString(in, "Enter your user name");
        System.out.println("\nYour said your name is: " + userName);

    }
}

