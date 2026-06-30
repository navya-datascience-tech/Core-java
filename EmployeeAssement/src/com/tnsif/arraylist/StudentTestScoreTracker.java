package com.tnsif.arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentTestScoreTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read array size
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        // Create array
        int[] arr = new int[n];

        // Read array elements
        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Create ArrayList
        ArrayList<Integer> list = new ArrayList<>();

        // Copy array to ArrayList
        for (int i = 0; i < n; i++) {
            list.add(arr[i]);
        }

        // Display ArrayList
        System.out.println("Elements in the ArrayList:");
        for (int num : list) {
            System.out.println(num);
        }

        sc.close();
    }
}