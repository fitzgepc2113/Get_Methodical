import java.util.Scanner;

public class FavNumbers {
    public static void main(String[] args) {

        int favNum = 0;
        double favDouble = 0;
        Scanner in = new Scanner(System.in);

        favNum = SafeInput.getInt(in, "Enter your favorite number");
        System.out.println("\nYour favorite number is: " + favNum);

        favDouble = SafeInput.getDouble(in, "Enter your favorite double value");
        System.out.println("\nYour favorite double you entered is: " + favDouble);


    }
}


