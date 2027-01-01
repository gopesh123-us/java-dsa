package com.gsdevops.dsa.deepak.arrays_operations;

public class MainApp1 {
  static void main() {
    int[] arr = {1, 2, 3, 4, 5};
    for (int i = 0; i < arr.length; i++) {
      System.out.println(arr[i]);
    }
    System.out.println("another way\n");
    for (int no : arr) {
      System.out.println(no);
    }
  }
}
