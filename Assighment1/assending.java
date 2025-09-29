package Assighment1;

import java.util.Arrays;

	public class assending {
	    public static void main(String[] args) {
	        // Example array, you can modify or accept input in other ways
	        int[] arr = {5, 3, 8, 6, 2};

	        // Calculate sum of array elements
	        int sum = 0;
	        for (int num : arr) {
	            sum += num;
	        }

	        // Sort array in ascending order
	        Arrays.sort(arr);

	        // Display results
	        System.out.println("Sum of array elements: " + sum);
	        System.out.print("Array elements in ascending order: ");
	        for (int num : arr) {
	            System.out.print(num + " ");
	        }
	        System.out.println(); // new line
	    }
	}


