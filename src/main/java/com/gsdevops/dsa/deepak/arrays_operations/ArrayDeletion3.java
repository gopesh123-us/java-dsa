package com.gsdevops.dsa.deepak.arrays_operations;

import java.util.Arrays;

public class ArrayDeletion3 {
  static void main() {
    int[] arr1 = {10, 20, 30, 40, 50, 90, 100};
    int pos = 2; // delete element 30 from position two
    // shift all elements
    System.out.println(Arrays.toString(arr1));
    for (int i = pos; i < arr1.length - 1; i++) {
      arr1[i] = arr1[i + 1];
      arr1[i + 1] = 0;
      System.out.println(Arrays.toString(arr1));
    }
    System.out.println(Arrays.toString(arr1));
  }
}
