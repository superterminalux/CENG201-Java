# Lab 8: Sorting Algorithms - Questions & Answers

## Exercise 1: Chocolate Distribution Using Merge Sort

### Time Complexity Table

| Operation | Time Complexity |
| :--- | :---: |
| Merge Sort | $O(n \log n)$ |
| Examining consecutive groups | $O(n)$ |

### Questions

* **Why is Merge Sort $O(n \log n)$?**
  Merge Sort uses the "divide and conquer" strategy. First, it repeatedly divides the array into two halves until each subarray has only one element; this takes $\log n$ levels. At each level, the `merge()` method compares and combines all $n$ elements, which takes $O(n)$ time. Multiplying the number of levels by the work per level gives $O(n \log n)$.

* **Why is examining the groups $O(n)$?**
  After sorting, we use a single `for` loop (a sliding window of size $m$) from `i = 0` to `n - m`. In each iteration, we only do a constant-time ($O(1)$) subtraction (`arr[i + m - 1] - arr[i]`) and comparison. Since the loop runs at most $n$ times, the time complexity is $O(n)$.