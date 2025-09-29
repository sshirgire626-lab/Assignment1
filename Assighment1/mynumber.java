package Assighment1;

public class mynumber {
	    private int number;

	    // Default constructor initializes number to 0
	    public mynumber() {
	        this.number = 0;
	    }

	    // Parameterized constructor to initialize to a given value
	    public mynumber(int number) {
	        this.number = number;
	    }

	    // Method to check if number is negative
	    public boolean isNegative() {
	        return this.number < 0;
	    }

	    // Method to check if number is positive
	    public boolean isPositive() {
	        return this.number > 0;
	    }

	    // Method to check if number is odd
	    public boolean isOdd() {
	        return this.number % 2 != 0;
	    }

	    // Method to check if number is even
	    public boolean isEven() {
	        return this.number % 2 == 0;
	    }

	    public static void main(String[] args) {
	        if (args.length == 0) {
	            System.out.println("Please provide a number as command line argument.");
	            return;
	        }

	        try {
	            int inputNumber = Integer.parseInt(args[0]);
	            mynumber myNum = new mynumber(inputNumber);

	            System.out.println("Number: " + inputNumber);
	            System.out.println("Is Negative? " + myNum.isNegative());
	            System.out.println("Is Positive? " + myNum.isPositive());
	            System.out.println("Is Odd? " + myNum.isOdd());
	            System.out.println("Is Even? " + myNum.isEven());

	        } catch (NumberFormatException e) {
	            System.out.println("Invalid input! Please enter a valid integer.");
	        }
	    }
	}



