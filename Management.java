public class Management {
    private static int size = 100;
    private static String[] messageIds = new String[size];
    private static String[] recipients = new String[size];
    private static String[] messages = new String[size];
    private static String[] hashes = new String[size];
    private static String[] senders = new String[size];

    private static int messageCount = 0;

    // Adds a message to the arrays
    public static void addMessage(String sender, String id, String recipient, String message, String hash) {
        if (messageCount < size) {
            senders[messageCount] = sender;
            messageIds[messageCount] = id;
            recipients[messageCount] = recipient;
            messages[messageCount] = message;
            hashes[messageCount] = hash;
            messageCount++;
        } else {
            System.out.println("Message storage is full.");
        }
    }

    // Displays the senders and recipients of all messages
    public static void displaySendersAndRecipients() {
        System.out.println("Senders and Recipients:");
        for (int i = 0; i < messageCount; i++) {
            System.out.println("Sender: " + senders[i] + ", Recipient: " + recipients[i]);
        }
    }

    // This method displays the longest message
    public static void displayLongestMessage() {
        if (messageCount == 0) {
            System.out.println("No messages to display.");
            return;
        }

        String longest = messages[0];
        for (int i = 1; i < messageCount; i++) {
            if (messages[i].length() > longest.length()) {
                longest = messages[i];
            }
        }
        System.out.println("Longest Message: " + longest);
    }

    // Searches for messages through the message ID
    public static void searchByMessageId(String id) {
        for (int i = 0; i < messageCount; i++) {
            if (messageIds[i].equals(id)) {
                System.out.println("Recipient: " + recipients[i]);
                System.out.println("Message: " + messages[i]);
                return;
            }
        }
        System.out.println("Message ID not found.");
    }

    // Searches for messages by inserting a recipient's phone number
    public static void searchMessagesByRecipient(String recipientNum) {
        boolean found = false;
        for (int i = 0; i < messageCount; i++) {
            // FIXED: Using correct recipients string array instead of broken Object[] recipient
            if (recipients[i].equals(recipientNum)) {
                System.out.println("Message to " + recipientNum + ": " + messages[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No messages found for recipient: " + recipientNum);
        }
    }

    // Deletes the messages through the use of message hash
    public static void deleteMessageByHash(String targetHash) {
        for (int i = 0; i < messageCount; i++) {
            // FIXED: Added missing equality check logic so it only deletes matching hashes
            if (hashes[i].equals(targetHash)) {
                System.out.println("Deleting message: " + messages[i]);

                // Shift elements to fill the gap
                for (int j = i; j < messageCount - 1; j++) {
                    senders[j] = senders[j + 1];
                    messageIds[j] = messageIds[j + 1];
                    recipients[j] = recipients[j + 1];
                    messages[j] = messages[j + 1];
                    hashes[j] = hashes[j + 1]; // FIXED: Adjusted array reference
                }

                // Clear the leftover index tracking values
                senders[messageCount - 1] = null;
                messageIds[messageCount - 1] = null;
                recipients[messageCount - 1] = null;
                messages[messageCount - 1] = null;
                hashes[messageCount - 1] = null;

                messageCount--;
                return;
            }
        }
        System.out.println("Hash not found.");
    }

    // Displays the full report of the messages sent
    public static void displayFullReport() {
        System.out.println("Full Message Report:");
        for (int i = 0; i < messageCount; i++) {
            System.out.println("Sender: " + senders[i]);
            System.out.println("Recipient: " + recipients[i]);
            System.out.println("Message ID: " + messageIds[i]);
            System.out.println("Message: " + messages[i]);
            System.out.println("Hash: " + hashes[i]);
            System.out.println("-----");
        }
    }
}
