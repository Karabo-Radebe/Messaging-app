/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */
public class MessageManager {

    private Message[] sentMessages = new Message[10];
    private Message[] storedMessages = new Message[10];
    private Message[] disregardedMessages = new Message[10];

    private int sentCount = 0;
    private int storedCount = 0;
    private int disregardCount = 0;

    // Add Sent Message
    public void addSentMessage(Message msg) {
        sentMessages[sentCount] = msg;
        sentCount++;
    }

    // Add Stored Message
    public void addStoredMessage(Message msg) {
        storedMessages[storedCount] = msg;
        storedCount++;
    }

    // Add Disregarded Message
    public void addDisregardedMessage(Message msg) {
        disregardedMessages[disregardCount] = msg;
        disregardCount++;
    }

    // Display Stored Messages
    public void displayStoredMessages() {

        for (int i = 0; i < storedCount; i++) {

            System.out.println(
                    storedMessages[i].printMessage()
            );

            System.out.println();
        }
    }

    // Longest Stored Message
    public String longestStoredMessage() {

        String longest = "";

        for (int i = 0; i < storedCount; i++) {

            if (storedMessages[i].getMessageText().length()
                    > longest.length()) {

                longest =
                        storedMessages[i].getMessageText();
            }
        }

        return longest;
    }
    // Search by Message ID
        public Message searchByID(String id) {

            for (int i = 0; i < storedCount; i++) {

                if (storedMessages[i].getMessageID().equals(id)) {

                    return storedMessages[i];
                }
            }

            return null;
        }

        // Search by Recipient
        public void searchByRecipient(String recipient) {

            for (int i = 0; i < storedCount; i++) {

                if (storedMessages[i].getRecipient().equals(recipient)) {

                    System.out.println(
                            storedMessages[i].getMessageText()
                    );
                }
            }
        }

        // Delete Message by Hash
                public boolean deleteByHash(String hash) {

            for (int i = 0; i < storedCount; i++) {

                if (storedMessages[i] != null &&
                        storedMessages[i].getMessageHash().equals(hash)) {

                    storedMessages[i] = null;

                    return true;
                }
            }

            return false;
        }

            // Display Report
            public void displayReport() {

        System.out.println("\n===== MESSAGE REPORT =====");

        for (int i = 0; i < sentCount; i++) {

            if (sentMessages[i] != null) {

                System.out.println("-----------------------");

                System.out.println(
                        "Message Hash: "
                        + sentMessages[i].getMessageHash()
                );

                System.out.println(
                        "Recipient: "
                        + sentMessages[i].getRecipient()
                );

                System.out.println(
                        "Message: "
                        + sentMessages[i].getMessageText()
                );

                System.out.println("-----------------------");
            }
        }
     }       
        }
