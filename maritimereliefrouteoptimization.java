import java.util.Arrays;

public class maritimereliefrouteoptimization {

    // Distance Matrix (Adjacency Matrix)
    static int[][] distanceMatrix = {
        {0, 15, 25, 35},
        {15, 0, 30, 28},
        {25, 30, 0, 20},
        {35, 28, 20, 0}
    };

      // Location names
    static String[] locations = {"Port A", "Port B", "Relief Center C","Relief Center D"};
    
       public static void insertionSort(int[] arr) {
        // Implemented the Insertion Sort logic
        int n = arr.length;
        // Start from the second element (index 1)
        for (int i = 1; i < n; ++i) {
            int key = arr[i]; // The element we want to insert into the sorted portion
            int j = i - 1;

            // Move elements of the sorted portion [0...i-1] that are greater than the key
            // to one position ahead of their current position
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            // Place the key in its correct sorted position
            arr[j + 1] = key;
        }
    } //end of a static method
      public static String binarySearch(int[] arr, int target) {
        // Implemented the Binary Search logic
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            // Find the middle index to split the array
            int mid = low + (high - low) / 2;

            // If the middle element is the target, we found it
            if (arr[mid] == target) {
                return String.valueOf(mid); // Return the index as a String
            }

            // If the target is greater, it must be in the right half
            if (arr[mid] < target) {
                low = mid + 1;
            }
            // If the target is smaller, it must be in the left half
            else {
                high = mid - 1;
            }
        }
        // If the loop finishes, the target was not in the array
        return "not found";
    } //end of a static method
     // Driver method
    public static void main(String[] args) {
        // Sorting and Searching
        int[] arr = {8, 3, 5, 1, 9, 2};
        System.out.println("Original array: " + Arrays.toString(arr));
        
        // 1. Sort the array first. This is essential for Binary Search.
        insertionSort(arr);
        System.out.println("Sorted Array:   " + Arrays.toString(arr));
        
        // 2. Now search the sorted array.
        System.out.println("Binary Search (5 found at index): " + binarySearch(arr, 5));
    }
}