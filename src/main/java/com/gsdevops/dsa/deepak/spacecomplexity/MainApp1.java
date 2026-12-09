package com.gsdevops.dsa.deepak.spacecomplexity;

public class MainApp1 {
    // arr is the input space
    public static void calcSum(int[] arr) {
        int total = 0; // Auxiliary space, temporary variable
        for (int i = 0; i < arr.length; i++) {
            total = total + arr[i];
        }

        System.out.println(total);
    }

    public static void main(String[] args) {
        int[] arr = { 10, 20, 40, 49, 89, 88 };
        calcSum(arr);
    }
}
