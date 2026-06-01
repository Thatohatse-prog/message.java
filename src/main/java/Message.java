/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


/**
 *
 * @author nthat
 */
import java.util.Random;

public class Message {
    private String messageID;
    private int numMessagesSent;
    private String recipient;
    private String message;
    private String messageHash;
    
    public Message(int num, String recipient, String message) {
        this.messageID = generateMessageID();
        this.numMessagesSent = num;
        this.recipient = recipient;
        this.message = message;
        this.messageHash = createMessageHash();
    }
    
    private String generateMessageID() {
        Random rand = new Random();
        long num = 1000000000L + (long)(rand.nextDouble() * 9000000000L);
        return String.valueOf(num);
    }
    
    public String createMessageHash() {
        String[] words = this.message.trim().split("\\s+");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        String hash = this.messageID.substring(0, 2) + ":" + this.numMessagesSent + ":" + (firstWord + lastWord);
        return hash.toUpperCase();
    }
    
    public String checkMessageID() {
        if (this.messageID.length() == 10) {
            return "Message ID generated: " + this.messageID;
        } else {
            return "Message ID invalid";
        }
    }
    
    public String checkRecipientCell() {
        if (this.recipient.length() <= 10 && this.recipient.startsWith("+")) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }
    
    public String checkMessageLength() {
        if (this.message.length() <= 250) {
            return "Message ready to send.";
        } else {
            int excess = this.message.length() - 250;
            return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        }
    }
    
    public String sentMessage(int choice) {
        switch (choice) {
            case 1: return "Message successfully sent.";
            case 2: return "Press 0 to delete the message.";
            case 3: return "Message successfully stored.";
            default: return "Invalid option selected.";
        }
    }
    
    // Getters
    public String getMessageID() { return messageID; }
    public String getMessageHash() { return messageHash; }
    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }

    String getMessageHash() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
} 