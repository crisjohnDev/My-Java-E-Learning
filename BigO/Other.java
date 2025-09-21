package BigO;

import java.util.Arrays;

public class Other {
    
    // O(1) - Constant Time
    // Example: Getting the first element of an array always takes 1 step, no matter the size.
    public static int getFirstElement(int[] arr) {
        return arr[0]; 
    }

    // O(n) - Linear Time
    // Example: Printing all elements in an array takes time proportional to the number of elements.
    public static void printAllElements(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // O(n²) - Quadratic Time
    // Example: Printing all pairs in an array requires nested loops, growing very fast.
    public static void printAllPairs(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                System.out.print("(" + arr[i] + "," + arr[j] + ") ");
            }
            System.out.println();
        }
    }

    // O(log n) - Logarithmic Time
    // Example: Binary search cuts the search space in half each step (like searching in a dictionary).
    public static int binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == target) return mid; // found
            else if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1; // not found
    }

    // O(n log n) - Linearithmic Time
    // Example: Merge Sort splits the array and merges them back. Faster than O(n²) sorting.
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        // O(1)
        System.out.println("O(1) Example (Constant Time):");
        System.out.println("Getting first element is always one step.");
        System.out.println("First element = " + getFirstElement(numbers));

        // O(n)
        System.out.println("\nO(n) Example (Linear Time):");
        System.out.println("Printing all elements takes time proportional to array size.");
        printAllElements(numbers);

        // O(n²)
        System.out.println("\nO(n²) Example (Quadratic Time):");
        System.out.println("Printing all pairs grows quickly as array size increases.");
        int[] small = {1, 2, 3};
        printAllPairs(small);

        // O(log n)
        System.out.println("\nO(log n) Example (Logarithmic Time):");
        System.out.println("Binary search cuts the search space in half each step.");
        int index = binarySearch(numbers, 30);
        if (index != -1)
            System.out.println("Found 30 at index: " + index);
        else
            System.out.println("30 not found");

        // O(n log n)
        System.out.println("\nO(n log n) Example (Linearithmic Time):");
        System.out.println("Merge sort splits array and merges back efficiently.");
        int[] unsorted = {5, 2, 9, 1, 6};
        System.out.println("Before sort: " + Arrays.toString(unsorted));
        mergeSort(unsorted, 0, unsorted.length - 1);
        System.out.println("After sort:  " + Arrays.toString(unsorted));
    }
}
