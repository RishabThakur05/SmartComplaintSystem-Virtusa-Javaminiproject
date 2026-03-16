package util;

import java.util.Scanner;

public class InputHelper {

    private static final Scanner sc = new Scanner(System.in);

    public static String readString(String prompt) {
        String val = "";
        while (val.isEmpty()) {
            System.out.print(prompt);
            val = sc.nextLine().trim();
            if (val.isEmpty()) System.out.println("  Input cannot be empty.");
        }
        return val;
    }

    public static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int val = Integer.parseInt(sc.nextLine().trim());
                if (val >= min && val <= max) return val;
                System.out.println("  Enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("  Invalid input. Enter a number.");
            }
        }
    }

    public static String statusFromChoice(int ch) {
        return switch (ch) {
            case 1 -> "Pending";
            case 2 -> "In Progress";
            case 3 -> "Resolved";
            case 4 -> "Rejected";
            default -> "Reopened";
        };
    }

    public static String chooseStatus() {
        System.out.println("1. Pending  2. In Progress  3. Resolved  4. Rejected  5. Reopened");
        int ch = readInt("Choose status: ", 1, 5);
        return statusFromChoice(ch);
    }
}
