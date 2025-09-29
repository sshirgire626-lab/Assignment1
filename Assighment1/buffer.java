package Assighment1;
    import java.io.BufferedReader;
	import java.io.InputStreamReader;
	import java.io.IOException;
	public class buffer {
	
	    public static void main(String[] args) {
	        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

	        try {
	            // Prompt user for input
	            System.out.print("Enter a number to generate its multiplication table: ");
	            String input = reader.readLine();

	            // Convert string to integer
	            int number = Integer.parseInt(input);

	            // Generate multiplication table
	            System.out.println("Multiplication Table for " + number + ":");
	            for (int i = 1; i <= 10; i++) {
	                System.out.println(number + " x " + i + " = " + (number * i));
	            }

	        } catch (IOException e) {
	            System.out.println("An I/O error occurred: " + e.getMessage());
	        } catch (NumberFormatException e) {
	            System.out.println("Invalid input! Please enter a valid integer.");
	        }
	    }
	}


