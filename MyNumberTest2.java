package java20marks;

public class MyNumberTest2 {

    // Inner class MyNumber
    static class MyNumber {
        private int number;

        // Default constructor
        public MyNumber() {
            this.number = 0;
        }

        // Parameterized constructor
        public MyNumber(int number) {
            this.number = number;
        }

        public boolean isNegative() {
            return number < 0;
        }

        public boolean isPositive() {
            return number > 0;
        }

        public boolean isOdd() {
            return number % 2 != 0;
        }

        public boolean isEven() {
            return number % 2 == 0;
        }

        public int getNumber() {
            return number;
        }
    }

    // Main method to use command-line argument
    public static void main(String[] args) {
        // Check for command-line input
        if (args.length == 0) {
            System.out.println("Please provide an integer value as a command-line argument.");
            return;
        }

        try {
            int input = Integer.parseInt(args[0]);

            // Create object using parameterized constructor
            MyNumber myNum = new MyNumber(input);

            // Display results
            System.out.println("Number: " + myNum.getNumber());
            System.out.println("Is Positive? " + myNum.isPositive());
            System.out.println("Is Negative? " + myNum.isNegative());
            System.out.println("Is Even? " + myNum.isEven());
            System.out.println("Is Odd? " + myNum.isOdd());

        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a valid integer.");
        }
    }
}
