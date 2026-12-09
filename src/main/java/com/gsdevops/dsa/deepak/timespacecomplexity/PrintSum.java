package com.gsdevops.dsa.deepak.timespacecomplexity;

public class PrintSum {
    public static void findSum(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }
        System.out.println("Total is: " + sum);
    }

    public static void main(String[] args) {
        findSum(4400000);
    }
}
