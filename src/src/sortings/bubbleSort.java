package sortings;

import java.util.Arrays;
import java.util.Scanner;

public class bubbleSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        bubSort(arr);
        System.out.println(Arrays.toString(arr));

    }
    private static int [] bubSort(int[] arr){
        for (int i = 0; i< arr.length - 1; i++){
            for(int j = 0; j< arr.length - 1 - i; j++){
                if(arr[j] > arr[j+1]){
                    swap(arr, i, j+1);
                }
            }
        }
        return arr;
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
