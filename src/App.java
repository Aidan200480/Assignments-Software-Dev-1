
public class Main {
    public static void main(String[] args) {

        // Interger Array Given
        int[] myArray = {10, 3, 295, 38, 20, 3, 4, 267, 2445, 10, 5566, 87, 93, 17, 10, 2, 87, 267, 3176, 3, 82};

        // Boolean Array set to the same length as the Int Array
        // The Checked Array will marks the duplicates
        boolean[] checked = new boolean[myArray.length];

        // Header For Response
        System.out.println("Duplicate numbers and each time they appear: ");

        // Outer Loop
        // Goes through each element in the given array
        for (int i = 0; i < myArray.length; i++) {
            // Skips the numbers that already been marked as checked
            if (checked[i]) {
                continue;
            }

            // Starts the count at 1
            int count = 1;

            // Inner Loop
            // Compares the current number to the rest of the array
            for (int j = i + 1; j < myArray.length; j++) {
                // Checks to see if the two numbers match up
                if (myArray[i] == myArray[j]) {
                    // Increases the count and marks the duplicate index as checked
                    count++;
                    checked[j] = true;
                }
            }

            // Prints out what numbers appeared more than once
            // As well as how many times that number appears
            if (count > 1) {
                System.out.println("Number " + myArray[i] + " appears " + count + " times.");
            }
        }

        // Reflection

        // After finishing this assignment I've learned
        // 1. How to manually compare values within an Array
        // 2. How to track elements in array's using loops
        // 3. I've also gained an better understanding of how nested loops
        // and boolean tracking can be used together to solve a problem incrementaly
    }
}
