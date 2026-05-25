/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Login login = new Login();

        // ================= REGISTRATION =================

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        System.out.print("Enter cell phone number: ");
        String phone = input.nextLine();

        String registrationMessage = login.registerUser(username, password, phone);

        System.out.println(registrationMessage);

        // ================= LOGIN =================

        System.out.print("Enter username to login: ");
        String loginUser = input.nextLine();

        System.out.print("Enter password to login: ");
        String loginPass = input.nextLine();

        boolean loginStatus =
                login.loginUser(loginUser, loginPass, username, password);

        System.out.println(login.returnLoginStatus(loginStatus, username));

        // ================= PART 2 =================

        if (loginStatus) {

            Message[] messages = new Message[10];

            int messageCount = 0;

            int option;

            do {

                System.out.println("\n===== MENU =====");
                System.out.println("1. Send Message");
                System.out.println("2. Show Messages");
                System.out.println("3. Delete Message");
                System.out.println("4. Search Message");
                System.out.println("5. Quit");

                System.out.print("Choose option: ");

                option = input.nextInt();
                input.nextLine();

                // SEND MESSAGE
                if (option == 1) {

                    System.out.print("Enter recipient number: ");
                    String recipient = input.nextLine();

                    System.out.print("Enter message: ");
                    String text = input.nextLine();

                    Message msg =
                            new Message(messageCount + 1, recipient, text);

                    if (msg.checkMessageLength()) {

                        messages[messageCount] = msg;

                        messageCount++;

                        System.out.println("Message sent successfully.");

                    } else {

                        System.out.println(
                                "Message exceeds 250 characters."
                        );
                    }
                }

                // SHOW MESSAGES
                else if (option == 2) {

                    for (int i = 0; i < messageCount; i++) {

                        if (messages[i] != null) {

                            System.out.println(
                                    "\n" + messages[i].printMessage()
                            );
                        }
                    }
                }

                // DELETE MESSAGE
                else if (option == 3) {

                    System.out.print(
                            "Enter message number to delete: "
                    );

                    int num = input.nextInt();

                    input.nextLine();

                    if (num > 0
                            && num <= messageCount
                            && messages[num - 1] != null) {

                        messages[num - 1] = null;

                        System.out.println("Message deleted.");

                    } else {

                        System.out.println("Invalid message number.");
                    }
                }

                // SEARCH MESSAGE
                else if (option == 4) {

                    System.out.print(
                            "Enter message number to search: "
                    );

                    int num = input.nextInt();

                    input.nextLine();

                    if (num > 0
                            && num <= messageCount
                            && messages[num - 1] != null) {

                        System.out.println(
                                messages[num - 1].printMessage()
                        );

                    } else {

                        System.out.println("Message not found.");
                    }
                }

            } while (option != 5);

            System.out.println("Goodbye!");
        }
    }
}