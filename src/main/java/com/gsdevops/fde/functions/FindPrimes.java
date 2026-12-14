/**
 * 
1. Prime numbers in a range
find_primes(start, end) to return a list of all prime numbers in the range,
including both endpoints. Display the list and its count.

EXPECTED OUTPUT
find_primes(10, 40)
Prime numbers: [11, 13, 17, 19, 23, 29, 31, 37]
Total prime numbers: 8

 */
package com.gsdevops.fde.functions;

import java.util.ArrayList;
import java.util.List;

public class FindPrimes {

    public static void main(String[] args) {
        List<Integer> primes = findPrimes(10, 40);
        System.out.println(primes);
        System.out.println("Total prime numbers: " + primes.size());
    }

    public static Boolean isPrime(Integer number) {
        Boolean isPrime = true;
        if (number > 2) {
            for (int i = 2; i < number; i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }
        return isPrime;
    }
    public static ArrayList<Integer> findPrimes(Integer start, Integer end) {
        ArrayList<Integer> listPrimes = new ArrayList<Integer>();
        for (int num = start; num <= end; num++) {
            Boolean result = isPrime(num);
            if (result) {
                listPrimes.add(num);
            }

        }

        return listPrimes;
    }
}

