package Assighment1;

public class mydate {
	    private int dd;
	    private int mm;
	    private int yy;

	    // Default constructor
	    public mydate() {
	        this.dd = 1;
	        this.mm = 1;
	        this.yy = 2000;
	    }

	    // Parameterized constructor
	    public mydate(int dd, int mm, int yy) {
	        this.dd = dd;
	        this.mm = mm;
	        this.yy = yy;
	    }

	    // Method to display date in dd-mm-yy format
	    public void displayDate() {
	        System.out.printf("%02d-%02d-%02d\n", this.dd, this.mm, this.yy % 100);
	    }

	    public static void main(String[] args) {
	        // Using default constructor
	        mydate date1 = new mydate();
	        System.out.print("Default Date: ");
	        date1.displayDate();

	        // Using parameterized constructor
	        mydate date2 = new mydate(15, 9, 2025);
	        System.out.print("Parameterized Date: ");
	        date2.displayDate();
	    }
	}


