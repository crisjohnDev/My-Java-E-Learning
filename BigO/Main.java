package BigO;

import java.util.Arrays;

public class Main {

    // O(1) - Constant Time
    public static int getFirstElement(int[] arr) {
        return arr[0]; // Always one step
    }

    // O(n) - Linear Time
    public static void printAllElements(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]); // Runs once per element
        }
    }

    // O(n²) - Quadratic Time
    public static void printAllPairs(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                System.out.println("(" + arr[i] + ", " + arr[j] + ")");
            }
        }
    }

    // O(log n) - Binary Search
    public static int binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1; // Not found
    }

    // O(n log n) - Merge Sort
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);      // sort left half
            mergeSort(arr, mid + 1, right); // sort right half

            merge(arr, left, mid, right);   // merge halves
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
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }

        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        // O(1)
        System.out.println("O(1) Example:");
        System.out.println("First element: " + getFirstElement(numbers));

        // O(n)
        System.out.println("\nO(n) Example:");
        printAllElements(numbers);

        // O(n²)
        System.out.println("\nO(n²) Example:");
        int[] smallNumbers = {1, 2, 3};
        printAllPairs(smallNumbers);

        // O(log n)
        System.out.println("\nO(log n) Example:");
        int index = binarySearch(numbers, 30);
        if (index != -1)
            System.out.println("Found 30 at index: " + index);
        else
            System.out.println("30 not found");

        // O(n log n)
        System.out.println("\nO(n log n) Example:");
        int[] unsorted = {5, 2, 9, 1, 6};
        System.out.println("Before sort: " + Arrays.toString(unsorted));
        mergeSort(unsorted, 0, unsorted.length - 1);
        System.out.println("After sort: " + Arrays.toString(unsorted));
    }
}
