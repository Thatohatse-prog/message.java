/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nthatohatse
 */
    import java.util.Scanner;

public class QuickChat {
    private static int totalMessagesSent = 0;
    private static final int MAX_MESSAGES = 100;
    private static Message[] sentMessages = new Message[MAX_MESSAGES];

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Login check from Part 1 - remove if you don't have Login.java yet
        // Login login = new Login();
        // if (!login.loginUser()) {
        // System.out.println("Login failed. Exiting.");
        // return;
        // }

        System.out.println("Welcome to QuickChat.");
        System.out.print("How many messages do you want to enter? ");
        int numMessages = input.nextInt();
        input.nextLine(); // consume newline

        boolean running = true;
        while (running) {
            System.out.println("\n1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Choose option: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    sendMessages(input, numMessages);
                    break;
                case 2:
                    System.out.println("Coming Soon.");
                    break;
                case 3:
                    running = false;
                    System.out.println("Total number of messages sent: " + returnTotalMessagess());
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        input.close();
    }

    public static void sendMessages(Scanner input, int limit) {
        for (int i = 0; i < limit; i++) {
            System.out.println("\n--- Message " + (i + 1) + " of " + limit + " ---");

            System.out.print("Enter recipient: ");
            String recipient = input.nextLine();

            System.out.print("Enter message: ");
            String message = input.nextLine();

            // Create message object
            Message msg = new Message(totalMessagesSent, recipient, message);

            // Check recipient format first
            String recipientResult = msg.checkRecipientCell();
            if (!recipientResult.equals("Cell phone number successfully captured.")) {
                System.out.println(recipientResult);
                i--; // retry this message
                continue;
            }

            // Check message length
            String lengthResult = msg.checkMessageLength();
            if (!lengthResult.equals("Message ready to send.")) {
                System.out.println(lengthResult);
                i--; // retry this message
                continue;
            }

            // Send/Disregard/Store menu
            System.out.println("1) Send Message");
            System.out.println("2) Disregard Message");
            System.out.println("3) Store Message to send later");
            System.out.print("Choose option: ");
            int sendChoice = input.nextInt();
            input.nextLine();

            String sendResult = msg.sentMessage(sendChoice);
            System.out.println(sendResult);

            // Only count as sent if option 1 chosen
            if (sendChoice == 1) {
                sentMessages[totalMessagesSent] = msg;
                totalMessagesSent++;

                // Display message details - exact order from brief
                System.out.println("Message ID: " + msg.getMessageID());
                System.out.println("Message Hash: " + msg.getMessageHash());
                System.out.println("Recipient: " + msg.getRecipient());
                System.out.println("Message: " + msg.getMessage());
            }
        }
    }

    public static int returnTotalMessagess() {
        return totalMessagesSent;
    }
}