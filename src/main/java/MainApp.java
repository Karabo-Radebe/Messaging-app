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

            MessageManager manager = new MessageManager();
            manager.addStoredMessage(
                new Message(
                    1,
                    "+27838884567",
                    "Where are you? You are late! I have asked you to be on time."
                )
            );

            manager.addStoredMessage(
                new Message(
                    2,
                    "+27831984567",
                    "Ok, I am leaving without you."
                )
            );

            int messageCount = 0;

            int option;

            do {

                System.out.println("\n===== MENU =====");
                System.out.println("1. Send Message");
                System.out.println("2. Show Messages");
                System.out.println("3. Delete Message");
                System.out.println("4. Search Message");
                System.out.println("5. Stored Message Menu");
                System.out.println("6. Quit");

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

                        manager.addSentMessage(msg);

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
                
                        // STORED MESSAGE MENU
        else if (option == 5) {

            int storedOption;

            do {

                System.out.println("\n===== STORED MESSAGE MENU =====");

                System.out.println("1. Display Stored Messages");
                System.out.println("2. Display Longest Message");
                System.out.println("3. Search By Message ID");
                System.out.println("4. Search By Recipient");
                System.out.println("5. Delete By Hash");
                System.out.println("6. Display Report");
                System.out.println("7. Back");

                System.out.print("Choose option: ");

                storedOption = input.nextInt();
                input.nextLine();

                if (storedOption == 1) {
                    manager.displayStoredMessages();
                }

                else if (storedOption == 2) {
                    System.out.println(manager.longestStoredMessage());
                }

                else if (storedOption == 3) {

                    System.out.print("Enter Message ID: ");
                    String id = input.nextLine();

                    Message result = manager.searchByID(id);

                    if (result != null) {
                        System.out.println(result.printMessage());
                    } else {
                        System.out.println("Message not found.");
                    }
                }

                else if (storedOption == 4) {

                    System.out.print("Enter recipient: ");
                    String recipient = input.nextLine();

                    manager.searchByRecipient(recipient);
                }

                else if (storedOption == 5) {

                    System.out.print("Enter hash: ");
                    String hash = input.nextLine();

                    if (manager.deleteByHash(hash)) {
                        System.out.println("Message deleted.");
                    } else {
                        System.out.println("Hash not found.");
                    }
                }

                else if (storedOption == 6) {
                    manager.displayReport();
                }

            } while (storedOption != 7);
}

            } while (option != 6);

            System.out.println("Goodbye!");
        }
    }
}