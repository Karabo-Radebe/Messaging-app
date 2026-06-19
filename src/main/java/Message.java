/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */
public class Message {

    private String messageID;
    private int messageNumber;
    private String recipient;
    private String messageText;

    // Constructor
    public Message(int messageNumber, String recipient, String messageText) {
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageID = generateMessageID();
    }

    // Generate random message ID
    public String generateMessageID() {
        int randomNum = (int)(Math.random() * 1000000000);
        return String.valueOf(randomNum);
    }

    // Check message length
    public boolean checkMessageLength() {
        return messageText.length() <= 250;
    }

    // Create message hash
    public String createMessageHash() {

        String firstTwo = messageID.substring(0, 2);

        String[] words = messageText.split(" ");

        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();

        return firstTwo + ":" + messageNumber + ":" + firstWord + lastWord;
    }

    // Print message details
    public String printMessage() {

        return "Message ID: " + messageID
                + "\nMessage Hash: " + createMessageHash()
                + "\nRecipient: " + recipient
                + "\nMessage: " + messageText;
    }
    public String getMessageID() {
    return messageID;
}

public String getRecipient() {
    return recipient;
}

public String getMessageText() {
    return messageText;
}

public String getMessageHash() {
    return createMessageHash();
}

public int getMessageNumber() {
    return messageNumber;
}   
}
