package Assighment1;

public class reverse {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide a number as a command line argument.");
            return;
        }

        try {
            // Parse the first command line argument as an integer
            int number = Integer.parseInt(args[0]);
            int reversed = 0;
            int originalNumber = number;

            // Reverse the number
            while (number != 0) {
                int digit = number % 10;
                reversed = reversed * 10 + digit;
                number /= 10;
            }

            // Print the reversed number
            System.out.println("Original Number: " + originalNumber);
            System.out.println("Reversed Number: " + reversed);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a valid integer.");
        }
    }
}

