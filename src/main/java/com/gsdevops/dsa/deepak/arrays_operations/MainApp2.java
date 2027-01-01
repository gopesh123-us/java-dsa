/**
 * @Generate purpose This program demonstrates how to insert an element at a specific index in an
 * array
 */
package com.gsdevops.dsa.deepak.arrays_operations;

import java.util.Arrays;

public class MainApp2 {
  static void main() {
    int[] arr = new int[] {10, 20, 30, 40, 50, 80};
    int myPosition = 2;
    int element = 111;

    System.out.println("Array: " + Arrays.toString(arr));
    int last_index = arr.length - 1;

    for (int i = last_index; i > myPosition; i--) {
      arr[i] = arr[i - 1];
    }
    arr[myPosition] = element;
    System.out.println("Array: " + Arrays.toString(arr));
  }
}
