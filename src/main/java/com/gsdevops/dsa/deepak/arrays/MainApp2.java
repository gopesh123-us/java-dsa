package com.gsdevops.dsa.deepak.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class MainApp2 {
  static void main() {
    int[] arr = new int[5];
    Scanner sc = new Scanner(System.in);
    for (int i = 0; i < arr.length; i++) {
      System.out.println(("Enter value " + (i + 1) + ": "));
      arr[i] = sc.nextInt();
    }
    System.out.println(Arrays.toString(arr));
  }
}
