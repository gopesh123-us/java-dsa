package com.gsdevops.dsa.deepak.arrays_operations;

import java.util.Arrays;

public class ArrayInsertion2 {
  static void main() {
    int[] arr = {10, 20, 30, 40, 50};
    int[] newArr = new int[arr.length + 1];
    System.out.println(Arrays.toString(arr));
    for (int i = 0; i < newArr.length; i++) {
      if (i < 2) {
        newArr[i] = arr[i];
      }
      if (i == 2) {
        newArr[i] = 111;
        continue;
      }
      if (i > 2) {
        newArr[i] = arr[i - 1];
      }
    }

    System.out.println(Arrays.toString(newArr));
  }
}
