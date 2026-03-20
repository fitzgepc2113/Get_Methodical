import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class DevTest {
    public static void main(String[] args) {


        Scanner in = new Scanner(System.in);

         String userName2 = SafeInput.getNonZeroLenString(in, "Enter your user name");
        System.out.println("\nYour said your name is: " + userName2);

        int numAny = SafeInput.getInt(in, "Enter any number");
        System.out.println("\nThe number you entered is: " + numAny);

         double doubleAny = SafeInput.getDouble(in, "Enter any double value");
        System.out.println("\nThe double value you entered is: " + doubleAny);

        int rangeNum = SafeInput.getRangedInt(in, "Enter a number", 1,30);
        System.out.println("\nThe number you entered is: " + rangeNum);

        double rangeNum2 = SafeInput.getRangedDouble(in, "Enter a number", 1,30);
        System.out.println("\nThe number you entered is: " + rangeNum2);

        boolean answerYN = SafeInput.getYNConfirm(in, "Please enter yes or no [Y/N");
        System.out.println("\n Your answer is: " + answerYN);

       String socialNum = "";
        socialNum = SafeInput.getRegExString(in, "Enter you SSN", "^\\d{3}-\\d{2}-\\d{4}$");


    }


}