package src;

import java.util.Scanner;

public class EmailAnalyser {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your email address");
        String email = scanner.nextLine().trim().toLowerCase();

        int indexOfAt = email.indexOf("@");
        int lastIndexOfAt = email.lastIndexOf("@");
        if (!email.contains("@")) {
            System.out.println("@ missing");
        } else if (indexOfAt != lastIndexOfAt) {
            System.out.println("Invalid: Multiple @ symbol detected");
        }

        else {

            String username = email.substring(0, indexOfAt);
            String domain = email.substring(indexOfAt + 1);
            if (username.isEmpty()) {
                System.out.println("username is empty");
            } else if (domain.isEmpty()) {
                System.out.println("Empty domain");
            } else if (!domain.contains(".")) {
                System.out.println("Invalid email");
            } else {
                System.out.println("Username: " + username);
                System.out.println("domain: %s".formatted(domain));
                if (domain.equals("gmail.com")) {

                    System.out.println("Gmail account: true");

                } else {

                    System.out.println("Gmail account: false");
                }
            }

        }
        scanner.close();
    }
}