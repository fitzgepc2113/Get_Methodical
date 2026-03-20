import java.util.Scanner;

public class CheckOut {
    public static void main(String[] args) {

        double itemPrice = 0;
        double totalPrice = 0;
        boolean anotherItem = false;
        Scanner in = new Scanner(System.in);

        do {
            itemPrice = SafeInput.getRangedDouble(in, "Enter item price", 0.50, 10.00);
            System.out.println("\nThe number you entered is: " + itemPrice);

            totalPrice = totalPrice + itemPrice;

            anotherItem = SafeInput.getYNConfirm(in, "Do you have another item to enter? [Y/N");
            System.out.println("\n Your answer is: " + anotherItem);

        }while (anotherItem);

        System.out.printf("Total:");
        System.out.printf("%.2f", + totalPrice);

    }

}
