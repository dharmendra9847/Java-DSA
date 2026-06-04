package com.mainapp;

public class MyMainApp {

    public static void main(String[] args) {

        int num[] = {1, 2, 3, 4, 5, 6, 7, 9, 10, 11, 12, 13, 14, 15};
        int target = 11;

        int result1 = linearSearch(num, target);
        int result2 = binarySearch(num, target);
        int result3 = binarySearchWithRecursive(num, target, 0, num.length-1);

        if (result1 != -1) {
            System.out.println("Element found at Index : " + result1);
        } else {
            System.out.println("Element not found");
        }
    }

    private static int binarySearchWithRecursive(int[] num, int target, int left, int right) {

        int steps = 0;
        if (left <= right) {
            steps++;
            int mid = (left + right) / 2;
            if (num[mid] == target) {
                System.out.println("Steps taken by binary Search With Recursive : " + steps);
                return mid;
            } else if (num[mid] < target) {
                return binarySearchWithRecursive(num, target, mid+1, right);
            } else {
                return binarySearchWithRecursive(num, target, left, mid-1);
            }
        }
        System.out.println("Steps taken by binary Search With Recursive : " + steps);
        return -1;
    }

    private static int linearSearch(int[] num, int target) {

        int steps = 0;

        for (int i = 0; i < num.length; i++) {
            steps++;
            if (num[i] == target) {
                System.out.println("Steps taken by linear : " + steps);
                return i;
            }
        }
        System.out.println("Steps taken by linear : " + steps);
        return -1;
    }

    private static int binarySearch(int[] num, int target) {

        int steps = 0;
        int left = 0;
        int right = num.length - 1;
        while (left <= right) {
            steps++;
            int mid = (left + right) / 2;
            if (num[mid] == target) {
                System.out.println("Steps taken by binary : " + steps);
                return mid;
            } else if (num[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        System.out.println("Steps taken by binary : " + steps);
        return -1;
    }
}
