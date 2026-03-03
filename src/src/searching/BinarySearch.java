package searching;

import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }
        int target = input.nextInt();

        System.out.println(binSearch(arr, target));



    }

    private static int binSearch(int[] arr, int target) {
        int s = 0;
        int e = arr.length - 1;
        for(int i = 0; i < arr.length; i++) {
            int mid = s + (e -s ) / 2;
            if(arr[mid] == target) {
                return mid;
            }else if (arr[mid]> target){
                s = mid - 1;
            }else {
                e = mid + 1;
            }
        }
        return -1;
    }
}

// or
//////////////////////////////
//private static int binSearch(int[] arr, int target) {
//    int s = 0;
//    int e = arr.length - 1;
//
//    while (s <= e) {
//        int mid = s + (e - s) / 2;
//
//        if (arr[mid] == target) {
//            return mid;
//        }
//        else if (arr[mid] > target) {
//            e = mid - 1;
//        }
//        else {
//            s = mid + 1;
//        }
//    }
//
//    return -1;
//}