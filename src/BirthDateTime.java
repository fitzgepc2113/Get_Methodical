import java.util.Scanner;

public class BirthDateTime {
    public static void main(String[] args) {

        int birthYear = 0;
        int birthMonth = 0;
        int birthDay = 0;
        int birthHour = 0;
        int birthMinute = 0;
        int monthDays = 0;
        Scanner in = new Scanner(System.in);

        birthYear = SafeInput.getRangedInt(in, "Enter the year you were born", 1950,2015);
        System.out.println("\nThe year you were born is: " + birthYear);

        birthMonth = SafeInput.getRangedInt(in, "Enter the month you were born", 1,12);
        System.out.println("\nThe month you were born is: " + birthMonth);

        switch(birthMonth) {
            case 2:
                monthDays = 28;
                break;
            case 4, 6, 9, 11:
                monthDays = 30;
                break;
            case 1, 3, 5, 7, 8, 10, 12:
                monthDays = 31;
                break;
        }

        birthDay = SafeInput.getRangedInt(in, "Enter the day you were born", 1, monthDays);
        System.out.println("\nThe day you were born is: " + birthDay);

        birthHour = SafeInput.getRangedInt(in, "Enter the hour you were born", 1,24);
        System.out.println("\nThe hour you were born is: " + birthHour);

        birthMinute = SafeInput.getRangedInt(in, "Enter the minute you were born", 1,59);
        System.out.println("\nThe minute you were born is: " + birthMinute);

    }
}
