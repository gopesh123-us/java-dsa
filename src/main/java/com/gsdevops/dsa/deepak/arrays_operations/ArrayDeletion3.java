package com.gsdevops.dsa.deepak.arrays_operations;

import java.util.Arrays;

public class ArrayDeletion3 {
  static void main() {
    int[] arr1 = {10, 20, 30, 40, 50};
    int[] arr2 = new int[arr1.length];
    int pos = 2; // delete element 30 from position two
    // shift all elements
    System.out.println(Arrays.toString(arr1));
    for (int i = 0; i < pos; i++) {
      arr2[i] = arr1[i];
    }
    for (int i = pos; i < arr2.length - 1; i++) {
      arr2[i] = arr1[i + 1];
    }
    System.out.println(Arrays.toString(arr2));
  }
}
