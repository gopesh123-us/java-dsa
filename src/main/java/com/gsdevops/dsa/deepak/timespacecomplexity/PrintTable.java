package com.gsdevops.dsa.deepak.timespacecomplexity;

// This has a time complexity of constant time
public class PrintTable {
    public static void printTable(int no) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(i * no);
        }
    }

    public static void main(String[] args) {
        printTable(1500);
    }
}
