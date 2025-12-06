import java.util.Scanner;

public class TextEncoderDecoder {

    // Method to encode a message
    public static String encodeMessage(String message, int shift) {
        StringBuilder encoded = new StringBuilder();
        for (char ch : message.toCharArray()) {
            if (Character.isLetter(ch)) {
                char base = Character.isUpperCase(ch) ? 'A' : 'a';
                encoded.append((char) ((ch - base + shift) % 26 + base));
            } else {
                encoded.append(ch); // Keep non-alphabetic characters unchanged
            }
        }
        return encoded.toString();
    }

    // Method to decode a message
    public static String decodeMessage(String message, int shift) {
        return encodeMessage(message, 26 - (shift % 26));
    }

    // Display menu to the user
    public static void displayMenu() {
        System.out.println("Menu:");
        System.out.println("1. Encode a message");
        System.out.println("2. Decode a message");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int shift = 0;
        boolean running = true;

        System.out.println("Welcome to the Text Encoder and Decoder!");

        while (running) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1: // Encode
                    System.out.print("Enter the message to encode: ");
                    String messageToEncode = scanner.nextLine();
                    System.out.print("Enter the shift value: ");
                    shift = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    System.out.println("Encoded Message: " +
                            encodeMessage(messageToEncode, shift));
                    break;

                case 2: // Decode
                    System.out.print("Enter the message to decode: ");
                    String messageToDecode = scanner.nextLine();
                    System.out.print("Enter the shift value: ");
                    shift = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    System.out.println("Decoded Message: " +
                            decodeMessage(messageToDecode, shift));
                    break;

                case 3: // Exit
                    System.out.println("Exiting the program. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }
}
