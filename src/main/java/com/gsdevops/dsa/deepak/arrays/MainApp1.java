package com.gsdevops.dsa.deepak.arrays;

import java.util.Arrays;

class Student{

}
class team {

}
public class MainApp1 {
    public static void main(String[] args) {
        int[] array, arrays; //both are arrays
        int myints[], b;
        int a[], c; // a is an array, and c is Integer
        int myInt, myArray[]; //myInt is int, and myArray is array
        myInt = 0;
        myArray = new int[10];
        a = new int[10];
        c = 10;
        int[]d;
        String[] names;
        Student[] students;
        students = new Student[5];
        int[] mynumbers = new int[]{1,1,6,0,2};



        System.out.println(((Object) c).getClass().getSimpleName());
        System.out.println(((Object) a).getClass().getSimpleName());
        System.out.println(((Object) myInt).getClass().getSimpleName());
        System.out.println(((Object) myArray).getClass().getSimpleName());
        try {
            team[] myteam = new team[-10];
        } catch(NegativeArraySizeException e){
            System.out.println("");
            System.out.println("::Message start::");
            System.out.println("Error:: "+e.getMessage());
            System.out.println("::Message end::");
        }
        System.out.println("Main: end");
        System.out.println(Arrays.toString(mynumbers));
        mynumbers[0] = 900;
        System.out.println(Arrays.toString(mynumbers));
        System.out.println("length: "+mynumbers.length);

        int[] tommyints = new int[5];
        System.out.println(Arrays.toString(tommyints));
    }
}
