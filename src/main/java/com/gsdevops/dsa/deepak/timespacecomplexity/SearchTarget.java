package com.gsdevops.dsa.deepak.timespacecomplexity;
// WAP to search a target number between 1 and n

public class SearchTarget {
    public static boolean search(int target, int n) {

        for (int i = 1; i <= n; i++) {
            if (i == target) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Boolean result = search(100, 250);
        System.out.println("Found: " + result);

    }
}
