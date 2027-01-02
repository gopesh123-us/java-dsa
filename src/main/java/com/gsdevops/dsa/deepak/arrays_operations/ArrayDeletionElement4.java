package com.gsdevops.dsa.deepak.arrays_operations;

import java.util.Arrays;

public class ArrayDeletionElement4 {
  static void main() {
    int[] arr = {20, 40, 30, 20, 10, 50};
    System.out.println(Arrays.toString(arr));
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] == 20) {
        for (int j = i; j < arr.length - 1; j++) {
          arr[j] = arr[j + 1];
          arr[j + 1] = 0;
        }
      }
    }
    System.out.println(Arrays.toString(arr));
  }
}
