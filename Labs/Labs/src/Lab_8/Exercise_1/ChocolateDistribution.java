package Lab_8.Exercise_1;

import java.util.Arrays;
import java.util.Scanner;

public class ChocolateDistribution {

    // Sorts the array in ascending order using Merge Sort
    public static void mergeSort(int[] arr, int left, int right) {

        // Step 1: Check whether the subarray has more than one element
        if (left < right) {

            // Step 2: Find the middle index safely
            int mid = left + (right - left) / 2;

            // Step 3: Recursively sort the left half
            mergeSort(arr, left, mid);

            // Step 4: Recursively sort the right half
            mergeSort(arr, mid + 1, right);

            // Step 5: Merge the two sorted halves
            merge(arr, left, mid, right);
        }
    }

    // Merges two sorted subarrays into the original array
    public static void merge(int[] arr, int left, int mid, int right) {

        // Step 1: Create temporary arrays for the left and right halves
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] leftArr = new int[n1];
        int[] rightArr = new int[n2];

        // Step 2: Copy the elements into the temporary arrays
        for (int i = 0; i < n1; i++) {
            leftArr[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArr[j] = arr[mid + 1 + j];
        }

        // Step 3: Initialize index variables for both arrays and the original array
        int i = 0;
        int j = 0;
        int k = left;

        // Step 4: Compare elements and copy the smaller one into the original array
        while (i < n1 && j < n2) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }

        // Step 5: Copy any remaining elements from leftArr or rightArr
        while (i < n1) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }
    }

    // Finds the m packets with the minimum difference between max and min
    public static int[] findMinDifference(int[] arr, int m) {

        int n = arr.length;

        // Step 1: Check whether the number of students is valid
        if (m <= 0 || m > n) {
            return null;
        }

        // Step 2: Sort the array using mergeSort()
        mergeSort(arr, 0, n - 1);

        // Step 3: Initialize the minimum difference
        int minDifference = Integer.MAX_VALUE;

        // Step 4: Store the starting index of the best group
        int startIndex = 0;

        // Step 5: Examine every consecutive group of m packets
        for (int i = 0; i <= n - m; i++) {

            // Step 6: Calculate the difference between the last and first elements
            int currentDiff = arr[i + m - 1] - arr[i];

            // Step 7: Update minDifference and startIndex if a smaller difference is found
            if (currentDiff < minDifference) {
                minDifference = currentDiff;
                startIndex = i;
            }
        }

        // Step 8: Create a new array of size m for the selected packets
        int[] selectedPackets = new int[m];

        // Step 9: Copy the selected m packets into the new array
        for (int i = 0; i < m; i++) {
            selectedPackets[i] = arr[startIndex + i];
        }

        // Step 10: Return the selected packets
        return selectedPackets;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter total number of chocolate packets: ");
        int n = input.nextInt();

        int[] packets = new int[n];

        System.out.println("Enter the chocolates in each packet:");
        for (int i = 0; i < n; i++) {
            packets[i] = input.nextInt();
        }

        System.out.print("Enter number of students: ");
        int m = input.nextInt();

        int[] result = findMinDifference(packets, m);

        if (result == null) {
            System.out.println("Invalid number of students!");
        } else {
            int minDifference = result[result.length - 1] - result[0];
            System.out.println("\nSelected packets: " + Arrays.toString(result));
            System.out.println("Minimum difference: " + minDifference);
        }

        input.close();
    }
}