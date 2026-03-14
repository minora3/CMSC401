// Alina Minor

import java.io.*;

public class CMSC401_A2 {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in)); //Create a BufferedReader to read input efficiently from standard input

        int n = Integer.parseInt(br.readLine());

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }

        int lower = quickSelect(arr, 0, n - 1, (n - 1) / 2); //lower median
        int upper = quickSelect(arr, 0, n - 1, n / 2); //upper median

        int result = (lower + upper) / 2; //optimal powerline can be anywhere between the two medians

        System.out.println(result);
    }

    static int quickSelect(int[] arr, int left, int right, int k) { //The quickselect algorithm finds the k-th smallest element in the array

        while (true) {

            if (left == right) {
                return arr[left];
            }

            int pivotIndex = partition(arr, left, right); //Partition the array and get the pivot's final position

            if (k == pivotIndex) {
                return arr[k];
            } 
            else if (k < pivotIndex) {
                right = pivotIndex - 1;
            } 
            else {
                left = pivotIndex + 1;
            }
        }
    }

    static int partition(int[] arr, int left, int right) { //Partition method rearranges elements around a pivot

        int pivot = arr[right];
        int i = left;

        for (int j = left; j < right; j++) { //Loop through the current segment of the array

            if (arr[j] <= pivot) {
                swap(arr, i, j);
                i++;
            }
        }

        swap(arr, i, right);

        return i;
    }

    static void swap(int[] arr, int i, int j) { //Swap two elements in the array

        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
