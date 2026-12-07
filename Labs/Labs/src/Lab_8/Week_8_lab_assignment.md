# Lab 8: Sorting Algortihms

## Exercise 1 - Chocolate Distribution Using Merge Sort

**Problem Statement:** Imagine that we have several chocolate packets, and each packet contains a different number of chocolates.
We have m students, and each student must receive exactly one packet.

Our goal is to distribute the packets so that the difference between the student receiving the most chocolates and the student receiving the fewest chocolates is as small as possible.


The solution will have two main parts:
1. Merge Sort: Sort the chocolate packets in ascending order.
2. Chocolate Distribution: Find the minimum difference among consecutive groups of m packets and return the packets with the lowest difference.

Your program should:
1. Read the number of packets (n).
2. Read the number of students (m).
3. Store the chocolate quantities in an array.
4. Call mergeSort() to sort the array.
5. Initialize minDifference to Integer.MAX_VALUE.
6. Examine every consecutive group of m packets.
7. Calculate the difference between the last and first elements of each group.
8. Update the minimum difference if a smaller value is found.
9. Return the minimum difference.


LAB8_Exercise1/
│── ChocolateDistribution.java

**Starter Code**:

`ChocolateDistribution.java`:
```java


public class ChocolateDistribution {

    // TODO 1: Implement Merge Sort.
    public static void mergeSort(int[] arr, int left, int right) {

        // Step 1: Check whether the subarray has more than one element.

        // Step 2: Find the middle index.

        // Step 3: Recursively sort the left half.

        // Step 4: Recursively sort the right half.

        // Step 5: Merge the two sorted halves.
    }

    // TODO 2: Merge two sorted subarrays.
    public static void merge(int[] arr, int left, int mid, int right) {

        // Step 1: Create temporary arrays for the left and right halves.

        // Step 2: Copy the elements into the temporary arrays.

        // Step 3: Initialize index variables for both arrays
        // and the original array.

        // Step 4: Compare elements and copy the smaller one
        // into the original array.

        // Step 5: Copy any remaining elements.
    }

    // TODO 3: Find the minimum difference.
    
    public static int[] findMinDifference(int[] arr, int m) {

        int n = arr.length;

        // Step 1: Check whether the number of students is valid.
        // If m <= 0 or m > n, return null.


        // Step 2: Sort the array using the mergeSort() method.


        // Step 3: Initialize the minimum difference.
        // Use Integer.MAX_VALUE.


        // Step 4: Create a variable to store the starting index
        // of the group that has the minimum difference.
        // Initialize it to 0.


        // Step 5: Examine every consecutive group of m packets.
        // Use a for loop from i = 0 to i <= n - m.


            // Step 6: Calculate the difference between the
            // last and first elements of the current group.


            // Step 7: If the calculated difference is smaller
            // than the current minimum difference:
            // - Update minDifference.
            // - Update the starting index of the selected group.


        // Step 8: Create a new integer array of size m
        // to store the selected packets.


        // Step 9: Copy the selected m packets from the sorted
        // array into the new array.


        // Step 10: Return the array containing the selected packets.
    }
}

```

**Expected Output**:
```
--İnput--
Enter total number of chocolate packets: 8
Enter the chocolates in each packet:
3 4 1 9 56 7 9 12
Enter number of students: 5

--Output--
Selected packets: [3, 4, 7, 9, 9]
Minimum difference: 6

```
**QUESTIONS:**

Operation	                    Time Complexity
Merge Sort	                        ?
Examining consecutive groups	    ?

- Why is Merge Sort O(n log n)?

- Why is examining the groups O(n)?

---

## Exercise 2: Finding the Kth Smallest and Kth Largest Element Using Quickselect

**Problem statement**: Given an array of integers and an integer k, find the kth smallest and kth largest elements in the array using the Quickselect algorithm, which is based on the partitioning technique used in Quick Sort.

Your program must:
1. Read an integer array from the user.
2. Read the value of k.
3. Find the kth smallest element.
4. Find the kth largest element.
5. Display both results.

Important rules:
- Do not sort the entire array using Arrays.sort().
- Implement the partition operation yourself.
- Use Quickselect to find the required elements.
- Assume all array elements are distinct to keep the exercise straightforward.
- k starts from 1, not 0.

Example:
Array: [7, 10, 4, 3, 20, 15]
k = 3
3rd smallest element: 7
3rd largest element: 10


**starter code**
`QuickSelectKSmallLarge.java`:
```java

import java.util.Scanner;

public class QuickSelectKSmallLarge {

    // TODO 1: Partition the array around the pivot.
    public static int partition(int[] arr, int low, int high) {

        // Step 1: Select the last element as the pivot.
        int pivot = __________________;

        // Step 2: Initialize the position for smaller elements.
        int i = __________________;

        // Step 3: Traverse the array from low to high - 1.
        for (int j = low; j < high; j++) {

            // Step 4: If the current element is smaller than pivot,
            // move it to the left side.
            if (__________________) {

                i++;

                // Swap arr[i] and arr[j].
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Step 5: Place the pivot in its correct position.
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        // Step 6: Return the pivot's final index.
        return __________________;
    }

    // TODO 2: Implement Quickselect.
    public static int quickSelect(int[] arr, int low,
                                  int high, int targetIndex) {

        // Step 1: Repeat while the search range is valid.
        while (__________________) {

            // Step 2: Partition the array.
            int pivotIndex = __________________;

            // Step 3: Check whether the pivot is the target.
            if (__________________) {
                return arr[pivotIndex];
            }

            // Step 4: If the target is on the left,
            // continue searching the left side.
            else if (__________________) {
                high = __________________;
            }

            // Step 5: Otherwise, search the right side.
            else {
                low = __________________;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = input.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        System.out.print("Enter k: ");
        int k = input.nextInt();

        if (k < 1 || k > n) {
            System.out.println("Invalid value of k!");
        } else {

            // Convert k to zero-based target indexes.
            int smallestIndex = k - 1;
            int largestIndex = n - k;

            // Use separate copies for the two searches.
            int[] smallestArray = arr.clone();
            int[] largestArray = arr.clone();

            int kthSmallest = quickSelect(
                smallestArray, 0, n - 1, smallestIndex
            );

            int kthLargest = quickSelect(
                largestArray, 0, n - 1, largestIndex
            );

            System.out.println("Kth smallest element: " + kthSmallest);
            System.out.println("Kth largest element: " + kthLargest);
        }

        input.close();
    }
}

```

**Expected Output:**

```
Enter number of elements: 6
Enter array elements:
7 10 4 3 20 15
Enter k: 3

--- Results ---
3th smallest element: 7
3th largest element: 10

```
---