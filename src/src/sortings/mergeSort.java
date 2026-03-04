package sortings;

import java.util.Arrays;

public class mergeSort {
    public static void main(String[] args) {
        int [] neww = {3,2,5,7,1,9,2,8};
        System.out.println("Before sorting");
        System.out.println(Arrays.toString(neww));
        System.out.println("After sorting");
        System.out.println(Arrays.toString(mergeSort(neww)));
    }

    static int[] mergeSort(int [] arr){
        if(arr.length==1){
            return arr;
        }

        int mid = arr.length/2;
        int [] left = mergeSort(Arrays.copyOfRange(arr, 0, mid));
        int [] right = mergeSort(Arrays.copyOfRange(arr, mid,arr.length));

        return merge(left, right);


    }

    private static int[] merge(int[] left, int[] right){
        int[] mix = new int [left.length + right.length];
        int i = 0;
        int k = 0;
        int j = 0;

        while (i<left.length && j < right.length){
            if(left[i] < right[j]){
                mix[k] = left[i];
                i++;

            } else{
                mix[k] = right[j];
                j++;

            }
            k++;
        }
        while(i<left.length){
            mix[k] =left[i];
            i++;
            k++;

        }
        while(j<right.length){
            mix[k] =right[j];
            j++;
            k++;

        }

        return mix;


    }
}
