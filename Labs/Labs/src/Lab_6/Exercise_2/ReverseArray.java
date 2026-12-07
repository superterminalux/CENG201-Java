package Lab_6.Exercise_2;

public class ReverseArray {

    // Reverses the array in-place using recursion
    public static void reverseArray(int[] arr, int left, int right) {

        // Base case: stop when the left index meets or crosses the right index
        if (left >= right) {
            return;
        }

        // Swap the elements at the left and right positions
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;

        // Recursive call: move left forward and right backward
        reverseArray(arr, left + 1, right - 1);
    }

    public static void displayArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        // Create the array with initial values
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Original array:");
        displayArray(numbers);
        System.out.println();

        // Call the recursive method from the first index to the last index
        reverseArray(numbers, 0, numbers.length - 1);

        System.out.println("Reversed array:");
        displayArray(numbers);
    }
}